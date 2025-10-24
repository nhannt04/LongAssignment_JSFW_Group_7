package com.example.job.controller.candidate;

import com.example.job.entity.Application;
import com.example.job.entity.User;
import com.example.job.http.Session;
import com.example.job.service.candidate.ApplicationServiceC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/candidate")
public class MyApplicationController {
    @Autowired
    private ApplicationServiceC applicationServiceC;
    @Autowired
    private Session httpSession;

    @GetMapping("/my-applications")
    public String myApplications(Model model) {
        User user = httpSession.getUser();
        model.addAttribute("user", user);
        String base64Image = httpSession.getBase64Image(user);
        model.addAttribute("base64Image", base64Image);
        List<Application> applications = applicationServiceC.findApplicationByUser(user);
        model.addAttribute("applications", applications);
        return "candidate/my-applications";
    }
}
