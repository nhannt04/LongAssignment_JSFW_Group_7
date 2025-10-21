package com.example.job.service.recruiter;

import com.example.job.entity.Company;
import com.example.job.entity.User;
import com.example.job.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CompanyService {
    @Autowired
    private CompanyRepository companyRepository;
    public void addCompany(Company company) {
        Company companyold = companyRepository.findByUsers(company.getUsers());
        if (companyold != null) {
            companyold.setCompanyName(company.getCompanyName());
            companyold.setAddress(company.getAddress());
            companyold.setWebsite(company.getWebsite());
            companyold.setDescription(company.getDescription());
            companyold.setImg(company.getImg());
            companyRepository.save(companyold);
        }else  {
            companyRepository.save(company);
        }
    }

    public Company findByUser(User user) {
        return  companyRepository.findByUsers(user);
    }
}
