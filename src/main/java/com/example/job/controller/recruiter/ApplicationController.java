package com.example.job.controller.recruiter;

import com.example.job.entity.User;
import com.example.job.http.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/recruiter")
public class ApplicationController {
    @Autowired
    private Session httpSession;
    @GetMapping("/applications")
    public String viewApplications(Model model) {
        User user = httpSession.getUser();
        model.addAttribute("user", user);
        String base64Image = httpSession.getBase64Image(user);
        model.addAttribute("base64Image", base64Image);
        return "recruiter/manage-applications";
    }

}
