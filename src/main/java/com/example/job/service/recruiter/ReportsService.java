package com.example.job.service.recruiter;

import com.example.job.dto.ReportsDTO;
import com.example.job.entity.Application;
import com.example.job.entity.Job;
import com.example.job.entity.User;
import com.example.job.repository.ApplicationRepository;
import com.example.job.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReportsService {
    @Autowired
    private JobRepository jobRepository;
    
    @Autowired
    private ApplicationRepository applicationRepository;
    
    // Lấy báo cáo đơn giản
    public List<ReportsDTO> getReports(User recruiter) {
        List<ReportsDTO> reports = new ArrayList<>();
        
        // Lấy tất cả jobs của recruiter
        List<Job> jobs = jobRepository.findJobsByEmployer_Users(recruiter);
        
        // Lấy tất cả applications của recruiter
        List<Application> allApplications = applicationRepository.findApplicationsByJob_Employer_Users(recruiter);
        
        // Tính toán cho từng job
        for (Job job : jobs) {
            ReportsDTO dto = new ReportsDTO();
            dto.setId(job.getId());
            dto.setJobTitle(job.getTitle());
            
            int total = 0;
            int pending = 0;
            int reviewed = 0;
            int accepted = 0;
            int rejected = 0;
            
            // Đếm applications cho job này
            for (Application app : allApplications) {
                if (app.getJob().getId().equals(job.getId())) {
                    total++;
                    
                    String status = app.getStatus();
                    if (status != null) {
                        if (status.equals("Pending")) {
                            pending++;
                        } else if (status.equals("Reviewed")) {
                            reviewed++;
                        } else if (status.equals("Accepted")) {
                            accepted++;
                        } else if (status.equals("Rejected")) {
                            rejected++;
                        }
                    }
                }
            }
            
            dto.setTotalApplications(total);
            dto.setPending(pending);
            dto.setReviewed(reviewed);
            dto.setAccepted(accepted);
            dto.setRejected(rejected);
            
            reports.add(dto);
        }
        
        return reports;
    }
}
