package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.models.Facility;

public interface FacilityRepository extends JpaRepository<Facility, Long> {
    @Query("SELECT f.displayName FROM Facility f")
    List<String> findAllDisplayNames();
}
