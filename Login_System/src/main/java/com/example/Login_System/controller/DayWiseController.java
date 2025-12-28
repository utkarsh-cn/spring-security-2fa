package com.example.Login_System.controller;

import com.example.Login_System.model.DayWise;
import com.example.Login_System.service.DayWiseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/daywise")
public class DayWiseController {

    @Autowired
    private DayWiseService dayWiseService;

    // Simple health check
    @GetMapping("/test")
    public String test() {
        return "DayWise Controller is up!";
    }

    // Get ALL DayWise rows
    @GetMapping("/all")
    public List<DayWise> getAllDayWise() {
        return dayWiseService.getAllDayWise();
    }

    @GetMapping("/{id}")
    public DayWise getById(@PathVariable Long id) {
        return dayWiseService.getDayWiseById(id);
    }

    @PutMapping("/update/{id}")
    public DayWise update(@PathVariable Long id, @RequestBody DayWise dayWise) {
        return dayWiseService.updateDayWise(id, dayWise);
    }

    @GetMapping("/search")
    public List<DayWise> search(@RequestParam String keyword) {
        return dayWiseService.searchDayWise(keyword);
    }
}
