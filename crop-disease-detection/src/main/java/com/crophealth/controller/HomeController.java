package com.crophealth.controller;

import com.crophealth.service.DiseaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Home Controller - Handles home page and navigation
 * 
 * @author Bindushree G
 */
@Controller
public class HomeController {

    @Autowired
    private DiseaseService diseaseService;

    /**
     * Home page
     */
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("stats", diseaseService.getStatistics());
        model.addAttribute("recentAnalyses", diseaseService.getRecentAnalyses());
        return "index";
    }

    /**
     * About page
     */
    @GetMapping("/about")
    public String about() {
        return "about";
    }
}
