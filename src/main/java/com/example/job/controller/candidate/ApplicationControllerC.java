package com.example.job.controller.candidate;

import com.example.job.entity.Application;
import com.example.job.entity.Candidate;
import com.example.job.entity.Job;
import com.example.job.entity.User;
import com.example.job.http.Session;
import com.example.job.service.candidate.ApplicationServiceC;
import com.example.job.service.candidate.CandidateServiceC;
import com.example.job.service.candidate.JobServiceC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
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
import java.time.Instant;
import java.util.UUID;

@Controller
@RequestMapping("/candidate")
public class ApplicationControllerC {
    @Autowired
    private ApplicationServiceC applicationService;
    @Autowired
    private CandidateServiceC candidateService;
    @Autowired
    private JobServiceC jobService;
    @Autowired
    private Session httpSession;

    // Thư mục lưu cover letter
    private static final String UPLOAD_DIR = "uploads/cover-letters/";

    @PostMapping("/apply-job")
    public String applyJob(
            @RequestParam Integer jobId,
            @RequestParam(required = false) MultipartFile coverLetterFile,
            RedirectAttributes redirectAttributes) {
        
        try {
            User user = httpSession.getUser();
            
            // Kiểm tra user đã đăng nhập
            if (user == null) {
                redirectAttributes.addFlashAttribute("errorMessage", "Vui lòng đăng nhập để ứng tuyển!");
                return "redirect:/login";
            }
            
            // Tìm candidate của user
            Candidate candidate = candidateService.findCandidateByUser(user);
            if (candidate == null) {
                redirectAttributes.addFlashAttribute("errorMessage", "Vui lòng hoàn thiện thông tin candidate trước khi ứng tuyển!");
                return "redirect:/candidate/my-candidates";
            }
            
            // Tìm job
            Job job = jobService.findById(jobId);
            if (job == null) {
                redirectAttributes.addFlashAttribute("errorMessage", "Công việc không tồn tại!");
                return "redirect:/candidate/jobs";
            }
            
            // Kiểm tra đã ứng tuyển chưa
            if (applicationService.hasApplied(candidate.getId(), jobId)) {
                redirectAttributes.addFlashAttribute("errorMessage", "Bạn đã ứng tuyển công việc này rồi!");
                return "redirect:/candidate/jobs";
            }
            
            // Tạo application mới
            Application application = new Application();
            application.setJob(job);
            application.setCandidate(candidate);
            application.setAppliedAt(Instant.now());
            application.setStatus("Pending");
            
            // Xử lý upload cover letter
            if (coverLetterFile != null && !coverLetterFile.isEmpty()) {
                try {
                    String fileName = saveFile(coverLetterFile);
                    String coverLetterUrl = "/uploads/cover-letters/" + fileName;
                    application.setCoverLetter(coverLetterUrl);
                } catch (IOException e) {
                    redirectAttributes.addFlashAttribute("errorMessage", "Lỗi khi upload cover letter: " + e.getMessage());
                    return "redirect:/candidate/jobs";
                }
            }
            
            // Lưu application
            applicationService.saveApplication(application);
            
            redirectAttributes.addFlashAttribute("successMessage", "Ứng tuyển thành công! Chúc bạn may mắn!");
            return "redirect:/candidate/jobs";
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra: " + e.getMessage());
            return "redirect:/candidate/jobs";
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

