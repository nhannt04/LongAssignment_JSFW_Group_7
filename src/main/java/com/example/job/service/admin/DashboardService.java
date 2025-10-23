package com.example.job.service.admin;

import com.example.job.repository.CandidateRepository;
import com.example.job.repository.CompanyRepository;
import com.example.job.repository.JobRepository;
import com.example.job.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JobRepository jobRepository;
    @Autowired
    private CandidateRepository candidateRepository;
    @Autowired
    private CompanyRepository companyRepository;

    public long countUser() {
        return userRepository.count();
    }

    public long countJob() {
        return jobRepository.count();
    }

    public long countCandidate() {
        return candidateRepository.count();
    }

    public long countCompany() {
        return companyRepository.count();
    }

}
