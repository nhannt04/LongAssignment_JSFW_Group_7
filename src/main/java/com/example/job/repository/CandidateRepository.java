package com.example.job.repository;

import com.example.job.entity.Candidate;
import com.example.job.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidateRepository extends JpaRepository<Candidate, Integer> {
    Candidate findCandidateByUser(User user);
}
