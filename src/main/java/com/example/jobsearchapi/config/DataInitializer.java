package com.example.jobsearchapi.config;

import com.example.jobsearchapi.model.Job;
import com.example.jobsearchapi.repository.JobRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {
    private final JobRepository jobRepository;
    public DataInitializer(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public void run(String[] args) {
        if (jobRepository.count() == 0) {
            Job job1 = new Job();
            job1.setTitle("Senior Java Developer");
            job1.setDescription("Spring Boot və Microservices təcrübəsi olan mütəxəssis axtarılır.");
            job1.setCategory("IT");
            job1.setLocation("Baku");
            job1.setSalary(3000.0);
            job1.setExperienceLevel("Senior");

            Job job2 = new Job();
            job2.setTitle("Marketing Specialist");
            job2.setDescription("Sosial media və rəqəmsal marketinq üzrə 2 il təcrübə.");
            job2.setCategory("Marketing");
            job2.setLocation("Remote");
            job2.setSalary(1200.0);
            job2.setExperienceLevel("Mid");

            Job job3 = new Job();
            job3.setTitle("Backend Engineer (Python)");
            job3.setDescription("Django və Flask ilə API-lərin hazırlanması.");
            job3.setCategory("IT");
            job3.setLocation("Baku");
            job3.setSalary(2500.0);
            job3.setExperienceLevel("Mid");

            Job job4 = new Job();
            job4.setTitle("UI/UX Designer");
            job4.setDescription("Figma və Adobe XD bilikləri mütləqdir.");
            job4.setCategory("Design");
            job4.setLocation("Remote");
            job4.setSalary(1800.0);
            job4.setExperienceLevel("Junior");

            jobRepository.saveAll(List.of(job1, job2, job3, job4));
            System.out.println(" Nümunə iş elanları bazaya əlavə edildi!");
        }
    }
}