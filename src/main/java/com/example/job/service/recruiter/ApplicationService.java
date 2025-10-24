package com.example.job.service.recruiter;

import com.example.job.entity.Application;
import com.example.job.entity.User;
import com.example.job.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {
    @Autowired
    private ApplicationRepository applicationRepository;

    public List<Application> getApplicationsByRecruiter(User employer) {
        return applicationRepository.findApplicationsByJob_Employer_Users(employer);
    }

    // Cập nhật status của application
    public void updateApplicationStatus(Integer applicationId, String status) {
        Application application = applicationRepository.findById(applicationId).orElse(null);
        if (application != null) {
            application.setStatus(status);
            applicationRepository.save(application);
        }
    }

    public Application getApplicationById(Integer id) {
        return applicationRepository.findById(id).orElse(null);
    }
}

