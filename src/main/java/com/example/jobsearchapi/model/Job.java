package com.example.jobsearchapi.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "jobs", indexes = {
        @Index(name = "idx_job_title", columnList = "title"),
        @Index(name = "idx_job_category", columnList = "category"),
        @Index(name = "idx_job_location", columnList = "location")
})
@Data
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;
    private String category;
    private String location;
    private Double salary;
    private String experienceLevel;
    private LocalDateTime createdAt = LocalDateTime.now();
}