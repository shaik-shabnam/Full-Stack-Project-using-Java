package com.example.jobportal.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.jobportal.model.Job;
import com.example.jobportal.repository.JobRepository;

@Service
public class JobService {
    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Optional<Job> getJobById(Long id) {
        return jobRepository.findById(id);
    }

    public List<Job> searchJobs(String title, String company, String location) {
        return jobRepository.findByTitleOrCompanyOrLocation(title, company, location);
    }

    public Job addJob(Job job) {
        return jobRepository.save(job);
    }

    public Optional<Job> updateJob(Long id, Job jobDetails) {
        return jobRepository.findById(id).map(job -> {
            job.setJobTitle(jobDetails.getJobTitle());
            job.setCompany(jobDetails.getCompany());
            job.setLocation(jobDetails.getLocation());
            job.setDescription(jobDetails.getDescription());
            job.setSalary(jobDetails.getSalary());
            return jobRepository.save(job);
        });
    }

    public boolean deleteJob(Long id) {
        if (jobRepository.existsById(id)) {
            jobRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
