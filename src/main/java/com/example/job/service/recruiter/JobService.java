package com.example.job.service.recruiter;

import com.example.job.entity.Job;
import com.example.job.entity.User;
import com.example.job.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class JobService {
    @Autowired
    private JobRepository jobRepository;

    public void createJob(Job job) {
        Job jobOld = jobRepository.getJobsByTitleAndEmployer(job.getTitle(), job.getEmployer());
        if (jobOld != null) {
            jobOld.setDescription(job.getDescription());
            jobOld.setRequirements(job.getRequirements());
            jobOld.setLocation(job.getLocation());
            jobOld.setSalaryRange(job.getSalaryRange());
            jobOld.setJobType(job.getJobType());
            jobOld.setStatus(job.getStatus());
            jobOld.setDeadline(job.getDeadline());
            jobOld.setIsActive(job.getIsActive());
            jobOld.setCreatedAt(Instant.now());
            jobRepository.save(jobOld);
        } else {
            job.setIsActive(true);
            job.setCreatedAt(Instant.now());
            jobRepository.save(job);
        }
    }

    public void deleteJob(Integer id) {
        jobRepository.deleteById(id);
    }

    public List<Job> findJobsByRecruiter(User user) {
        return jobRepository.findJobsByEmployer_Users(user);
    }

    public void save(Job job) {
        jobRepository.save(job);
    }

    public Job findById(Integer jobId) {
        return jobRepository.findById(jobId).orElse(null);
    }
}
