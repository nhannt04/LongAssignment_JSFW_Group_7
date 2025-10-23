package com.example.job.controller.admin;

import com.example.job.entity.User;
import com.example.job.http.Session;
import com.example.job.service.admin.DashboardService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    @Autowired
    private DashboardService dashboardService;
    @Autowired
    private Session session;
    @GetMapping("/admin/home")
    public String dashboard(Model model) {
        model.addAttribute("userCount", dashboardService.countUser());
        model.addAttribute("companyCount", dashboardService.countCompany());
        model.addAttribute("jobCount", dashboardService.countJob());
        model.addAttribute("candidateCount", dashboardService.countCandidate());
        User user = session.getUser();
        model.addAttribute("user", user);
        String base64Image = session.getBase64Image(user);
        model.addAttribute("base64Image", base64Image);
        return "admin/dashboard";
    }
}
