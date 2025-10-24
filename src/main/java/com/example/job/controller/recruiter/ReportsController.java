package com.example.job.controller.recruiter;

import com.example.job.dto.ReportsDTO;
import com.example.job.entity.User;
import com.example.job.http.Session;
import com.example.job.service.recruiter.ReportsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/recruiter")
public class ReportsController {
    @Autowired
    private Session httpSession;
    
    @Autowired
    private ReportsService reportsService;
    
    @GetMapping("/reports")
    public String reports(Model model) {
        User user = httpSession.getUser();
        model.addAttribute("user", user);
        String base64Image = httpSession.getBase64Image(user);
        model.addAttribute("base64Image", base64Image);
        
        // Lấy báo cáo
        List<ReportsDTO> reports = reportsService.getReports(user);
        model.addAttribute("reports", reports);
        
        return "recruiter/reports";
    }
}
