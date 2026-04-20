package com.example.jobsearchapi.service;

import com.example.jobsearchapi.dto.JobDTO;
import com.example.jobsearchapi.dto.JobRequestDto;
import com.example.jobsearchapi.model.Job;
import com.example.jobsearchapi.repository.JobRepository;
import com.example.jobsearchapi.repository.JobSpecification;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@Transactional
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public JobDTO saveJob(JobRequestDto dto) {
        Job job = new Job();
        mapDtoToEntity(dto, job);
        job.setCreatedAt(LocalDateTime.now());
        return convertToDTO(jobRepository.save(job));
    }

    public JobDTO updateJob(Long id, JobRequestDto dto) {
        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("İş tapılmadı, ID: " + id));

        mapDtoToEntity(dto, existingJob);


        return convertToDTO(jobRepository.save(existingJob));
    }

    public Page<JobDTO> searchJobs(String location, String category, Double minSalary, String keyword, int page, int size) {
        Specification<Job> spec = Specification.where(JobSpecification.hasLocation(location))
                .and(JobSpecification.hasCategory(category))
                .and(JobSpecification.hasMinSalary(minSalary))
                .and(JobSpecification.hasKeyword(keyword));

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return jobRepository.findAll(spec, pageable).map(this::convertToDTO);
    }

    public void deleteJob(Long id) {
        if (!jobRepository.existsById(id)) {
            throw new RuntimeException("İş tapılmadı, ID: " + id);
        }
        jobRepository.deleteById(id);
    }

    private void mapDtoToEntity(JobRequestDto dto, Job job) {
        job.setTitle(dto.getTitle());
        job.setDescription(dto.getDescription());
        job.setCategory(dto.getCategory());
        job.setLocation(dto.getLocation());
        job.setSalary(dto.getSalary());
        job.setExperienceLevel(dto.getExperienceLevel());
    }

    private JobDTO convertToDTO(Job job) {
        JobDTO dto = new JobDTO();
        dto.setId(job.getId());
        dto.setTitle(job.getTitle());
        dto.setDescription(job.getDescription());
        dto.setCategory(job.getCategory());
        dto.setLocation(job.getLocation());
        dto.setSalary(job.getSalary());
        dto.setExperienceLevel(job.getExperienceLevel());
        dto.setCreatedAt(job.getCreatedAt());
        return dto;
    }
}