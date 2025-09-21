package com.example.Food.Controller;

import com.example.Food.Service.GeminiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/waste")
public class FoodWasteController {
    @Autowired
    private GeminiService geminiService;

    @PostMapping("/analyze")
    public String analyzeWasteFood(
            @RequestParam("file")MultipartFile file
            )
    {
        try{
            return geminiService.analyzeFoodWaste(file);
        } catch (Exception e) {
            return "Error = " + e.getMessage();
        }
    }
}
