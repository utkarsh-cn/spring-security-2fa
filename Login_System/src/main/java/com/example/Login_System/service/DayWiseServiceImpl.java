// src/main/java/com/example/Login_System/service/DayWiseServiceImpl.java
package com.example.Login_System.service;

import com.example.Login_System.model.DayWise;
import com.example.Login_System.repository.DayWiseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service  // ✅ CRITICAL: Makes this a Spring Bean
public class DayWiseServiceImpl implements DayWiseService {  // ✅ Implements interface

    @Autowired
    private DayWiseRepository dayWiseRepository;

    @Override
    public List<DayWise> getAllDayWise() {
        return dayWiseRepository.findAll();
    }

    @Override
    public DayWise getDayWiseById(Long id) {
        return dayWiseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("DayWise not found with id: " + id));
    }

    @Override
    public DayWise updateDayWise(Long id, DayWise updated) {
        DayWise existing = getDayWiseById(id);
        existing.setDate(updated.getDate());
        existing.setConfirmed(updated.getConfirmed());
        existing.setDeaths(updated.getDeaths());
        existing.setRecovered(updated.getRecovered());
        existing.setActive(updated.getActive());
        existing.setNewCases(updated.getNewCases());
        existing.setNewDeaths(updated.getNewDeaths());
        existing.setNewRecovered(updated.getNewRecovered());
        existing.setDeaths100Cases(updated.getDeaths100Cases());
        existing.setRecovered100Cases(updated.getRecovered100Cases());
        existing.setDeaths100Recovered(updated.getDeaths100Recovered());
        existing.setNoOfCountries(updated.getNoOfCountries());
        return dayWiseRepository.save(existing);
    }

    @Override
    public List<DayWise> searchDayWise(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllDayWise();
        }
        return dayWiseRepository.findAll(); // Update with search later
    }
}
