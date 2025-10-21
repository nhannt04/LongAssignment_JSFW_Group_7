package com.example.job.controller.recruiter;

import com.example.job.entity.Company;
import com.example.job.entity.Job;
import com.example.job.entity.JobCategory;
import com.example.job.entity.User;
import com.example.job.http.Session;
import com.example.job.repository.CompanyRepository;
import com.example.job.repository.JobCategoryRepository;
import com.example.job.repository.JobRepository;
import com.example.job.service.recruiter.JobCategoryService;
import com.example.job.service.recruiter.JobService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Base64;
import java.util.List;

@Controller
@RequestMapping("/recruiter")
public class RecruiterHomeController {
    @Autowired
    private Session httpSession;
    @Autowired
    private CompanyRepository companyRepository;
    @Autowired
    private JobService jobService;
    @Autowired
    private JobCategoryService jobCategoryService;


    @GetMapping("/manage-jobs")
    public String home(Model model) {

        User user = httpSession.getUser();
        model.addAttribute("user", user);
        String base64Image = httpSession.getBase64Image(user);
        model.addAttribute("base64Image", base64Image);
        List<Job> jobs = jobService.findJobsByRecruiter(user);
        model.addAttribute("jobs", jobs);

        model.addAttribute("jobCategories", jobCategoryService.findAll());
        
        return "recruiter/manage-jobs";
    }
}
