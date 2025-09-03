package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.ApplicantNotes;

public interface NotesRepository extends JpaRepository<ApplicantNotes, Long> {

}
