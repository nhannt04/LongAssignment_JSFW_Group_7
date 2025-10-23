package com.example.job.service.admin;

import com.example.job.entity.JobCategory;
import com.example.job.repository.JobCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminJobCategoryService {
    @Autowired
    private JobCategoryRepository jobCategoryRepository;


    public List<JobCategory> findAll() {
        return jobCategoryRepository.findAll();
    }

    public void save(JobCategory jobCategory) {
        jobCategoryRepository.save(jobCategory);
    }

    public JobCategory findById(Integer id) {
        return jobCategoryRepository.findById(id).orElse(null);
    }

    public void deleteById(Integer id) {
        jobCategoryRepository.deleteById(id);
    }
}

