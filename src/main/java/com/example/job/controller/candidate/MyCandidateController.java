package com.example.job.controller.candidate;

import com.example.job.entity.Candidate;
import com.example.job.entity.User;
import com.example.job.http.Session;
import com.example.job.service.candidate.CandidateServiceC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.UUID;

@Controller
@RequestMapping("/candidate")
public class MyCandidateController {
    @Autowired
    private CandidateServiceC candidateServiceC;
    @Autowired
    private Session httpSession;

    // Thư mục lưu file CV
    private static final String UPLOAD_DIR = "uploads/cv/";

    @GetMapping("/my-candidates")
    public String myCandidates(Model model) {
        User user = httpSession.getUser();
        model.addAttribute("user", user);
        String base64Image = httpSession.getBase64Image(user);
        model.addAttribute("base64Image", base64Image);
        Candidate candidate = candidateServiceC.findCandidateByUser(user);
        model.addAttribute("candidate", candidate);
        return "candidate/my-candidate";
    }

    @PostMapping("/my-candidates")
    public String updateCandidate(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfBirth,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String experience,
            @RequestParam(required = false) MultipartFile cvFile,
            RedirectAttributes redirectAttributes,
            Model model) {
        
        try {
            User user = httpSession.getUser();
            
            // Tìm hoặc tạo mới Candidate
            Candidate candidate = candidateServiceC.findCandidateByUser(user);
            if (candidate == null) {
                candidate = new Candidate();
                candidate.setUser(user);
            }
            
            // Cập nhật thông tin
            candidate.setDateOfBirth(dateOfBirth);
            candidate.setAddress(address);
            candidate.setExperience(experience);
            
            // Xử lý upload file CV
            if (cvFile != null && !cvFile.isEmpty()) {
                try {
                    String fileName = saveFile(cvFile);
                    String cvUrl = "/uploads/cv/" + fileName;
                    candidate.setResumeUrl(cvUrl);
                } catch (IOException e) {
                    redirectAttributes.addFlashAttribute("errorMessage", "Lỗi khi upload file CV: " + e.getMessage());
                    return "redirect:/candidate/my-candidates";
                }
            }
            
            // Lưu vào database
            candidateServiceC.saveOrUpdateCandidate(candidate);
            
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật thông tin thành công!");
            return "redirect:/candidate/my-candidates";
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra: " + e.getMessage());
            return "redirect:/candidate/my-candidates";
        }
    }
    
    // Phương thức lưu file
    private String saveFile(MultipartFile file) throws IOException {
        // Tạo thư mục nếu chưa tồn tại
        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        // Tạo tên file unique
        String originalFileName = file.getOriginalFilename();
        String fileExtension = "";
        if (originalFileName != null && originalFileName.contains(".")) {
            fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
        }
        String newFileName = UUID.randomUUID().toString() + fileExtension;
        
        // Lưu file
        Path filePath = uploadPath.resolve(newFileName);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        
        return newFileName;
    }
}
