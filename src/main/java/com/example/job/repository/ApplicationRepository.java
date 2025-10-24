package com.example.job.repository;

import com.example.job.entity.Application;
import com.example.job.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {
    List<Application> findApplicationsByCandidate_User(User candidateUser);
    List<Application> findApplicationsByJob_Employer_Users(User recruiterUser);
}
