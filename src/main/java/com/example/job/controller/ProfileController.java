package com.example.job.controller;

import com.example.job.entity.User;
import com.example.job.http.Session;
import com.example.job.service.RegisterService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
public class ProfileController {

    @Autowired
    private Session httpSession;
    @Autowired
    private RegisterService registerService;
    @GetMapping("/profile")
    public String profileForm(Model model) {
        User user = httpSession.getUser();
        model.addAttribute("user", user);
        String base64Image = httpSession.getBase64Image(user);
        model.addAttribute("base64Image", base64Image);
        return "/recruiter/profile";
    }

    @GetMapping("/profileC")
    public String profileFormC(Model model) {
        User user = httpSession.getUser();
        model.addAttribute("user", user);
        String base64Image = httpSession.getBase64Image(user);
        model.addAttribute("base64Image", base64Image);
        return "/candidate/profile";
    }

    @PostMapping("/update-profile")
    public String updateProfile(@RequestParam("fullname") String fullname,
                                @RequestParam("email") String email,
                                @RequestParam(value = "phone", required = false) String phone,
                                @RequestParam(value = "newPassword", required = false) String newPassword,
                                @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
                                RedirectAttributes redirectAttributes) {
        try {
            User user = httpSession.getUser();
            if (user == null) {
                return "redirect:/login";
            }

            // Cập nhật thông tin cơ bản
            user.setFullname(fullname);
            user.setEmail(email);
            user.setPhone(phone);


            // Cập nhật ảnh nếu có
            if (imageFile != null && !imageFile.isEmpty()) {
                user.setImg(imageFile.getBytes());
            }
            user.setPassword(newPassword);
            // Lưu vào database
            registerService.register(user);

            // Cập nhật session
            httpSession.setAttribute(user);

            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật thông tin thành công!");
            return "redirect:/recruiter/home";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Lỗi: " + e.getMessage());
            return "redirect:/recruiter/home";
        }
    }
}
