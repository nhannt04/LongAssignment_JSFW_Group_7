package com.example.job.controller.admin;

import com.example.job.entity.JobCategory;
import com.example.job.entity.User;
import com.example.job.http.Session;
import com.example.job.service.admin.AdminJobCategoryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/job-categories")
public class JobCategoriesController {

    @Autowired
    private Session session;
    @Autowired
    private AdminJobCategoryService jobCategoryService;

    @GetMapping("/add-new")
    public String addNewJobCategory() {
        return "admin/job-category-management";
    }

    @PostMapping("/add-new")
    public String addNewJobCategory(@RequestParam String name) {
        JobCategory jobCategory = new JobCategory();
        jobCategory.setCategoryName(name);
        jobCategoryService.save(jobCategory);
        return "redirect:/admin/job-categories/list";
    }

    @GetMapping("/list")
    public String jobCategories(Model model) {
        model.addAttribute("jobCategories", jobCategoryService.findAll());
        User user = session.getUser();
        model.addAttribute("user", user);
        String base64Image = session.getBase64Image(user);
        model.addAttribute("base64Image", base64Image);
        return "admin/job-category-management";
    }

    @GetMapping("/update/{id}")
    public String updateJobCategory(@PathVariable Integer id, Model model) {
        JobCategory jobCategory = jobCategoryService.findById(id);
        model.addAttribute("jobCategory", jobCategory);
        return "admin/job-category-management";
    }

    @PostMapping("/update/{id}")
    public String updateJobCategory(@PathVariable Integer id, @RequestParam String name) {
        JobCategory jobCategory = jobCategoryService.findById(id);
        jobCategory.setCategoryName(name);
        jobCategoryService.save(jobCategory);
        return "redirect:/admin/job-categories/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteJobCategory(@PathVariable Integer id) {
        jobCategoryService.deleteById(id);
        return "redirect:/admin/job-categories/list";
    }
}
