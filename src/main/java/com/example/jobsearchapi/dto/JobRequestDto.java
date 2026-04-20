package com.example.jobsearchapi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class JobRequestDto {

    @NotBlank(message = "Başlıq boş ola bilməz")
    private String title;

    @NotBlank(message = "Təsvir mütləqdir")
    private String description;

    @NotBlank(message = "Kateqoriya seçilməlidir")
    private String category;
    private String location;

    @Min(value = 0, message = "Maaş mənfi ola bilməz")
    private Double salary;
    private String experienceLevel;
}