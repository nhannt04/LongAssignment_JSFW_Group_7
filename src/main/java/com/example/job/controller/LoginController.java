package com.example.job.controller;

import com.example.job.entity.User;
import com.example.job.service.LoginService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Base64;

import static com.example.job.enums.Role.*;

@Controller
public class LoginController {
    @Autowired
    private HttpSession httpSession;
    @Autowired
    private LoginService loginService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, RedirectAttributes redirectAttributes) {
        User user = loginService.login(username, password);
        if (user != null) {
            httpSession.setAttribute("user", user);
            if (!user.getIsActive()){
                redirectAttributes.addFlashAttribute("errorMessage", "Tài khoản của bạn đã bị khóa");
                return "redirect:/login";
            }
            String base64Image =  Base64.getEncoder().encodeToString(user.getImg());
            redirectAttributes.addFlashAttribute("base64Image", base64Image);
            switch (user.getRole()) {
                case ADMIN:
                    return "redirect:/admin/home";
                case CANDIDATE:
                    return "redirect:/candidate/jobs";
                case RECRUITER:
                    return "redirect:/recruiter/manage-jobs";
                default:
                    return "redirect:/login";
            }
        }
        redirectAttributes.addFlashAttribute("errorMessage","Tài khoản không hợp lệ!!!");
        return "redirect:/login";
    }

    @PostMapping("/logout")
    public String logout(HttpSession httpSession) {
        httpSession.invalidate();
        return "redirect:/login";
    }
}
