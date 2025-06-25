package com.jobquest.backend.service;

import com.jobquest.backend.entity.Job;
import com.jobquest.backend.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job addJob(Job job) {
        return jobRepository.save(job);
    }

    public Optional<Job> getJobById(Long id) {
        return jobRepository.findById(id);
    }

    public Job updateJob(Long id, Job jobDetails) {
        Optional<Job> jobData = jobRepository.findById(id);
        if (jobData.isPresent()) {
            Job job = jobData.get();
            job.setJobTitle(jobDetails.getJobTitle());
            job.setCompany(jobDetails.getCompany());
            job.setStatus(jobDetails.getStatus());
            return jobRepository.save(job);
        }
        return null;
    }

    public boolean deleteJob(Long id) {
        if (jobRepository.existsById(id)) {
            jobRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
