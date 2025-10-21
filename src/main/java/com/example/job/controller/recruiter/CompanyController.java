package com.example.job.controller.recruiter;

import com.example.job.entity.Company;
import com.example.job.entity.User;
import com.example.job.http.Session;
import com.example.job.repository.CompanyRepository;
import com.example.job.service.recruiter.CompanyService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/recruiter")
public class CompanyController {
    @Autowired
    private CompanyService companyService;
    
    @Autowired
    private Session httpSession;

    @GetMapping("/company")
    public String companyForm(Model model) {
        User user = httpSession.getUser();
        model.addAttribute("user", user);
        String base64Image = httpSession.getBase64Image(user);
        model.addAttribute("base64Image", base64Image);
        Company company = companyService.findByUser(user);
        model.addAttribute("company", company);
        String companyImage = httpSession.getBase64Image(company);
        model.addAttribute("companyImage", companyImage);
        return "recruiter/company-profile";
    }
    
    @PostMapping("/company")
    public String saveCompany(@RequestParam("companyName") String companyName,
                              @RequestParam(value = "address", required = false) String address,
                              @RequestParam(value = "website", required = false) String website,
                              @RequestParam(value = "description", required = false) String description,
                              @RequestParam(value = "companyImageFile", required = false) MultipartFile imageFile,
                              RedirectAttributes redirectAttributes, Model model) {
        try {
            User user = httpSession.getUser();
            model.addAttribute("user", user);
            String base64Image = httpSession.getBase64Image(user);
            model.addAttribute("base64Image", base64Image);
            if (user == null) {
                return "redirect:/login";
            }
            Company company = new Company();
            company.setCompanyName(companyName);
            company.setAddress(address);
            company.setWebsite(website);
            company.setDescription(description);
            company.setUsers(user);

            if (imageFile != null && !imageFile.isEmpty()) {
                company.setImg(imageFile.getBytes());
            }

            companyService.addCompany(company);
            
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật thông tin công ty thành công!");
            return "redirect:/recruiter/home";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Lỗi: " + e.getMessage());
            return "redirect:/recruiter/home";
        }
    }
}
