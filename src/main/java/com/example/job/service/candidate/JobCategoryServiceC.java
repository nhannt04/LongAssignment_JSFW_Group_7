package com.example.job.service.candidate;

import com.example.job.entity.JobCategory;
import com.example.job.repository.JobCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobCategoryServiceC {
    @Autowired
    private JobCategoryRepository jobCategoryRepository;

    public List<JobCategory> findAll() {
        return jobCategoryRepository.findAll();
    }
}
