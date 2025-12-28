// src/main/java/com/example/Login_System/repository/DayWiseRepository.java
package com.example.Login_System.repository;

import com.example.Login_System.model.DayWise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface DayWiseRepository extends JpaRepository<DayWise, Long> {
    @Query("SELECT d FROM DayWise d WHERE LOWER(d.date) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<DayWise> search(@Param("keyword") String keyword);
}
