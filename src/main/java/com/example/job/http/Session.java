package com.example.job.http;

import com.example.job.entity.Company;
import com.example.job.entity.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.Base64;

@Controller
public class Session {
    @Autowired
    private HttpSession httpSession;

    public User getUser() {
        User user = (User) httpSession.getAttribute("user");
        return user;
    }

    public String getBase64Image(User user) {
        if (user != null && user.getImg() != null) {
            return Base64.getEncoder().encodeToString(user.getImg());
        }
        return null;
    }

    public void setAttribute(User user) {
        httpSession.setAttribute("user", user);
    }

    public String getBase64Image(Company company) {
        if (company != null && company.getImg() != null) {
            return Base64.getEncoder().encodeToString(company.getImg());
        }
        return null;
    }
}
