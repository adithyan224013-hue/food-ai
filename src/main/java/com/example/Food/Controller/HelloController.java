package com.example.Food.Controller;

import com.example.Food.Service.GeminiService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class HelloController {
    @Autowired
    private GeminiService geminiService;

    // Show upload page
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("result", "Welcome! Upload a waste food image to get started.");
        return "index";
    }

    // Handle file upload
    @PostMapping("/upload")
    public String handleFileUpload(@RequestParam("file") MultipartFile file, Model model) {
        try {
            String result = geminiService.analyzeFoodWaste(file);
            model.addAttribute("result", result);
        } catch (Exception e) {
            model.addAttribute("result", "Error: " + e.getMessage());
        }
        return "index";
    }
}
