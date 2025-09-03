package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.Applicant;

public interface ApplicantRepository extends JpaRepository<Applicant, Long> {

}