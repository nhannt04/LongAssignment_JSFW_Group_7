package com.example.job.service.candidate;

import com.example.job.entity.Application;
import com.example.job.entity.User;
import com.example.job.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationServiceC {
    @Autowired
    private ApplicationRepository applicationRepository;

    public List<Application> findApplicationByUser(User user) {
        return applicationRepository.findApplicationsByCandidate_User(user);
    }

    public Application saveApplication(Application application) {
        return applicationRepository.save(application);
    }

    public boolean hasApplied(Integer candidateId, Integer jobId) {
        return applicationRepository.findAll().stream()
                .anyMatch(app -> app.getCandidate().getId().equals(candidateId) 
                        && app.getJob().getId().equals(jobId));
    }
}