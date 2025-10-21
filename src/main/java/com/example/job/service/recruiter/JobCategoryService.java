package com.example.job.service.recruiter;

import com.example.job.entity.JobCategory;
import com.example.job.repository.JobCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobCategoryService {
    @Autowired
    private JobCategoryRepository jobCategoryRepository;

    public List<JobCategory> findAll() {
        return jobCategoryRepository.findAll();
    }

    public JobCategory findById(Integer categoryId) {
        return jobCategoryRepository.findById(categoryId).orElse(null);
    }
}
