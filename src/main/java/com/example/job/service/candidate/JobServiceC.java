package com.example.job.service.candidate;

import com.example.job.entity.Job;
import com.example.job.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobServiceC {
    @Autowired
    private JobRepository jobRepository;

    public List<Job> findAll() {
        return jobRepository.findAll();
    }

    public Job findById(Integer jobId) {
        return jobRepository.findById(jobId).orElse(null);
    }
}
