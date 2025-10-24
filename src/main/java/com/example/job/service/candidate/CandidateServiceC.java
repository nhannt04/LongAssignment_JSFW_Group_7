package com.example.job.service.candidate;

import com.example.job.entity.Candidate;
import com.example.job.entity.User;
import com.example.job.repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CandidateServiceC {
    @Autowired
    private CandidateRepository candidateRepository;

    public Candidate findCandidateByUser(User user) {
        return candidateRepository.findCandidateByUser(user);
    }

    public Candidate saveOrUpdateCandidate(Candidate candidate) {
        return candidateRepository.save(candidate);
    }
}
