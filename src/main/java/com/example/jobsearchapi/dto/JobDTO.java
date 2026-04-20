package com.example.jobsearchapi.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class JobDTO {
    private Long id;
    private String title;
    private String description;
    private String category;
    private String location;
    private Double salary;
    private String experienceLevel;
    private LocalDateTime createdAt;
}
