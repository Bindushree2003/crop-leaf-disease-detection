package com.crophealth.controller;

import com.crophealth.model.Disease;
import com.crophealth.service.DiseaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;

/**
 * Disease Controller - Handles disease detection and web pages
 * 
 * @author Bindushree G
 */
@Controller
public class DiseaseController {

    @Autowired
    private DiseaseService diseaseService;

    /**
     * Display all diseases
     */
    @GetMapping("/diseases")
    public String listDiseases(Model model) {
        List<Disease> diseases = diseaseService.getAllDiseases();
        List<String> cropTypes = diseaseService.getAllCropTypes();
        
        model.addAttribute("diseases", diseases);
        model.addAttribute("cropTypes", cropTypes);
        return "diseases";
    }

    /**
     * Display disease details
     */
    @GetMapping("/diseases/{id}")
    public String diseaseDetails(@PathVariable Long id, Model model) {
        Disease disease = diseaseService.getDiseaseById(id);
        
        if (disease == null) {
            return "redirect:/diseases";
        }
        
        model.addAttribute("disease", disease);
        return "disease-details";
    }

    /**
     * Search diseases
     */
    @GetMapping("/diseases/search")
    public String searchDiseases(@RequestParam String keyword, Model model) {
        List<Disease> diseases = diseaseService.searchDiseases(keyword);
        List<String> cropTypes = diseaseService.getAllCropTypes();
        
        model.addAttribute("diseases", diseases);
        model.addAttribute("cropTypes", cropTypes);
        model.addAttribute("keyword", keyword);
        return "diseases";
    }

    /**
     * Filter diseases by crop type
     */
    @GetMapping("/diseases/crop/{cropType}")
    public String filterByCrop(@PathVariable String cropType, Model model) {
        List<Disease> diseases = diseaseService.getDiseasesByCrop(cropType);
        List<String> cropTypes = diseaseService.getAllCropTypes();
        
        model.addAttribute("diseases", diseases);
        model.addAttribute("cropTypes", cropTypes);
        model.addAttribute("selectedCrop", cropType);
        return "diseases";
    }

    /**
     * Show analyze page
     */
    @GetMapping("/analyze")
    public String showAnalyzePage() {
        return "analyze";
    }

    /**
     * Analyze uploaded image
     */
    @PostMapping("/analyze")
    public String analyzeImage(@RequestParam("image") MultipartFile file,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        
        // Check if file is empty
        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Please select an image to upload");
            return "redirect:/analyze";
        }

        // Check file type
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            redirectAttributes.addFlashAttribute("error", "Please upload a valid image file");
            return "redirect:/analyze";
        }

        // Analyze the image
        Map<String, Object> result = diseaseService.analyzeImage(file);

        if ((Boolean) result.get("success")) {
            model.addAttribute("disease", result.get("disease"));
            model.addAttribute("confidence", result.get("confidence"));
            model.addAttribute("features", result.get("features"));
            model.addAttribute("imageName", file.getOriginalFilename());
            return "result";
        } else {
            redirectAttributes.addFlashAttribute("error", result.get("message"));
            return "redirect:/analyze";
        }
    }

    /**
     * Display analysis history
     */
    @GetMapping("/history")
    public String showHistory(Model model) {
        model.addAttribute("records", diseaseService.getAnalysisHistory());
        return "history";
    }
}
