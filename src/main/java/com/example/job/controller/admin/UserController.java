package com.example.job.controller.admin;

import com.example.job.entity.User;
import com.example.job.enums.Role;
import com.example.job.http.Session;
import com.example.job.service.admin.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/user-management")
public class UserController {
    @Autowired
    private Session session;
    @Autowired
    private UserService userService;

    @GetMapping("/list")
    public String user(Model model) {
        model.addAttribute("users", userService.findAll());
        User user = session.getUser();
        model.addAttribute("user", user);
        String base64Image = session.getBase64Image(user);
        model.addAttribute("base64Image", base64Image);
        model.addAttribute("roles", Role.values());
        return "admin/user-management";
    }

    @GetMapping("/deactivate/{id}")
    public String deactivateUser(@PathVariable("id") Integer id) {
        userService.updateUserStatus(id, false);
        return "redirect:/admin/user-management/list";
    }


    @GetMapping("/activate/{id}")
    public String activateUser(@PathVariable("id") Integer id) {
        userService.updateUserStatus(id, true);
        return "redirect:/admin/user-management/list";
    }

    @PostMapping("/update-role/{id}")
    public String updateRole(@PathVariable("id") Integer id
            ,@RequestParam Role role) {
        userService.updateUserRole(id, role);
        return "redirect:/admin/user-management/list";
    }


}