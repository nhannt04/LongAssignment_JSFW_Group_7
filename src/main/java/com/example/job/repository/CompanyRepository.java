package com.example.job.repository;

import com.example.job.entity.Company;
import com.example.job.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company,Integer> {
    Company findByUsers(User users);
}
