package com.example.job.controller.recruiter;

import com.example.job.entity.Application;
import com.example.job.entity.User;
import com.example.job.http.Session;
import com.example.job.service.recruiter.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/recruiter")
public class ApplicationController {
    @Autowired
    private Session httpSession;
    
    @Autowired
    private ApplicationService applicationService;
    
    // Xem danh sách applications
    @GetMapping("/applications")
    public String viewApplications(Model model) {
        User user = httpSession.getUser();
        model.addAttribute("user", user);
        String base64Image = httpSession.getBase64Image(user);
        model.addAttribute("base64Image", base64Image);
        
        // Lấy tất cả applications của các job thuộc recruiter này
        List<Application> applications = applicationService.getApplicationsByRecruiter(user);
        model.addAttribute("applications", applications);
        
        return "recruiter/manage-applications";
    }
    
    // Cập nhật status của application
    @PostMapping("/applications/update-status")
    public String updateStatus(
            @RequestParam Integer applicationId,
            @RequestParam String status,
            RedirectAttributes redirectAttributes) {
        
        try {
            applicationService.updateApplicationStatus(applicationId, status);
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật trạng thái thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra: " + e.getMessage());
        }
        
        return "redirect:/recruiter/applications";
    }
}
