package com.example.job.repository;

import com.example.job.entity.Company;
import com.example.job.entity.Job;
import com.example.job.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Integer> {
    Job getJobsByTitleAndEmployer(String title, Company employer);
    List<Job> findByEmployer(Company employer);

    List<Job> findJobsByEmployer_Users(User user);
}
