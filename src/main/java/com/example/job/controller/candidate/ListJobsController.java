package com.example.job.controller.candidate;

import com.example.job.entity.Job;
import com.example.job.entity.JobCategory;
import com.example.job.entity.User;
import com.example.job.http.Session;
import com.example.job.service.candidate.JobCategoryServiceC;
import com.example.job.service.candidate.JobServiceC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/candidate")
public class ListJobsController {
    @Autowired
    private JobServiceC jobService;
    @Autowired
    private JobCategoryServiceC jobCategoryService;
    @Autowired
    private Session httpSession;

    @RequestMapping("/jobs")
    public String listJobs(Model model) {
        User user = httpSession.getUser();
        model.addAttribute("user", user);
        String base64Image = httpSession.getBase64Image(user);
        model.addAttribute("base64Image", base64Image);
        
        List<Job> jobs = jobService.findAll();
        model.addAttribute("jobs", jobs);

        Map<Integer, String> companyLogos = new HashMap<>();
        for (Job job : jobs) {
            if (job.getEmployer() != null) {
                String companyLogo = httpSession.getBase64Image(job.getEmployer());
                if (companyLogo != null) {
                    companyLogos.put(job.getEmployer().getId(), companyLogo);
                }
            }
        }
        model.addAttribute("companyLogos", companyLogos);
        
        List<JobCategory> jobCategories = jobCategoryService.findAll();
        model.addAttribute("jobCategories", jobCategories);
        return "candidate/list-jobs";
    }
}
