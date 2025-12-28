// src/main/java/com/example/Login_System/service/DayWiseService.java
package com.example.Login_System.service;

import com.example.Login_System.model.DayWise;
import java.util.List;

public interface DayWiseService {
    List<DayWise> getAllDayWise();
    DayWise getDayWiseById(Long id);
    DayWise updateDayWise(Long id, DayWise dayWise);
    List<DayWise> searchDayWise(String keyword);
}
