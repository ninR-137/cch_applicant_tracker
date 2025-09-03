package com.example.demo.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    
    @ManyToMany(mappedBy = "appliedJobs")
    private List<Applicant> applicants = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "facility_id", nullable = false)
    private Facility facility;

    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Schedule> schedules = new ArrayList<>();

    public void addApplicant(Applicant applicant) {
        if (applicants == null) {
            applicants = new ArrayList<>();
        }
        applicants.add(applicant);
        applicant.applyToJob(this);
    }
    
    public void removeApplicant(Applicant applicant) {
        if (applicants != null) {
            applicants.remove(applicant);
            applicant.withdrawFromJob(this);
        }
    }
}
