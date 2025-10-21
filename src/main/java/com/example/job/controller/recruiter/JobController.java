package com.example.job.controller.recruiter;

import com.example.job.entity.Company;
import com.example.job.entity.Job;
import com.example.job.entity.JobCategory;
import com.example.job.entity.User;
import com.example.job.repository.CompanyRepository;
import com.example.job.repository.JobCategoryRepository;
import com.example.job.repository.JobRepository;
import com.example.job.service.recruiter.CompanyService;
import com.example.job.service.recruiter.JobCategoryService;
import com.example.job.service.recruiter.JobService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/recruiter")
public class JobController {

    @Autowired
    private CompanyService companyService;
    @Autowired
    private JobService jobService;
    @Autowired
    private JobCategoryService jobCategoryService;
    @Autowired
    private HttpSession httpSession;

    @PostMapping("/jobs")
    public String createJob(@RequestParam("title") String title,
                            @RequestParam("description") String description,
                            @RequestParam("requirements") String requirements,
                            @RequestParam("salaryRange") String salaryRange,
                            @RequestParam("location") String location,
                            @RequestParam("categoryId") Integer categoryId,
                            @RequestParam("deadline") LocalDate deadline,
                            @RequestParam("jobType") String jobType,
                            RedirectAttributes redirectAttributes) {
        try {
            User user = (User) httpSession.getAttribute("user");
            if (user == null) {
                return "redirect:/login";
            }
            
            Company company = companyService.findByUser(user);
            if (company == null) {
                redirectAttributes.addFlashAttribute("errorMessage", "Vui lòng tạo thông tin công ty trước!");
                return "redirect:/recruiter/home";
            }
            
            JobCategory category = jobCategoryService.findById(categoryId);
            if (category == null) {
                redirectAttributes.addFlashAttribute("errorMessage", "Danh mục công việc không hợp lệ!");
                return "redirect:/recruiter/home";
            }
            
            Job job = new Job();
            job.setTitle(title);
            job.setDescription(description);
            job.setRequirements(requirements);
            job.setSalaryRange(salaryRange);
            job.setLocation(location);
            job.setJobType(jobType);
            job.setDeadline(deadline);
            job.setEmployer(company);
            job.setCategory(category);
            job.setStatus("Open");
            job.setIsActive(true);
            
            jobService.save(job);
            
            redirectAttributes.addFlashAttribute("successMessage", "Tạo công việc thành công!");
            return "redirect:/recruiter/home";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Lỗi: " + e.getMessage());
            return "redirect:/recruiter/home";
        }
    }
    
    @PostMapping("/jobs/update")
    public String updateJob(@RequestParam("jobId") Integer jobId,
                            @RequestParam("title") String title,
                            @RequestParam("description") String description,
                            @RequestParam("requirements") String requirements,
                            @RequestParam("salaryRange") String salaryRange,
                            @RequestParam("location") String location,
                            @RequestParam("categoryId") Integer categoryId,
                            @RequestParam("deadline") LocalDate deadline,
                            @RequestParam("jobType") String jobType,
                            RedirectAttributes redirectAttributes) {
        try {
            Job job = jobService.findById(jobId);
            if (job == null) {
                redirectAttributes.addFlashAttribute("errorMessage", "Công việc không tồn tại!");
                return "redirect:/recruiter/home";
            }
            
            JobCategory category = jobCategoryService.findById(categoryId);
            if (category == null) {
                redirectAttributes.addFlashAttribute("errorMessage", "Danh mục công việc không hợp lệ!");
                return "redirect:/recruiter/home";
            }
            
            job.setTitle(title);
            job.setDescription(description);
            job.setRequirements(requirements);
            job.setSalaryRange(salaryRange);
            job.setLocation(location);
            job.setJobType(jobType);
            job.setDeadline(deadline);
            job.setCategory(category);
            
            jobService.save(job);
            
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật công việc thành công!");
            return "redirect:/recruiter/home";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Lỗi: " + e.getMessage());
            return "redirect:/recruiter/home";
        }
    }
    
    @PostMapping("/jobs/delete")
    public String deleteJob(@RequestParam("jobId") Integer jobId,
                            RedirectAttributes redirectAttributes) {
        try {
            jobService.deleteJob(jobId);
            redirectAttributes.addFlashAttribute("successMessage", "Xóa công việc thành công!");
            return "redirect:/recruiter/home";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Lỗi: " + e.getMessage());
            return "redirect:/recruiter/home";
        }
    }
    
    @PostMapping("/jobs/close")
    public String closeJob(@RequestParam("jobId") Integer jobId,
                          RedirectAttributes redirectAttributes) {
        try {
            Job job = jobService.findById(jobId);
            if (job == null) {
                redirectAttributes.addFlashAttribute("errorMessage", "Công việc không tồn tại!");
                return "redirect:/recruiter/home";
            }
            
            job.setStatus("Closed");
            job.setIsActive(false);
            jobService.save(job);
            
            redirectAttributes.addFlashAttribute("successMessage", "Đóng công việc thành công!");
            return "redirect:/recruiter/home";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Lỗi: " + e.getMessage());
            return "redirect:/recruiter/home";
        }
    }
}
