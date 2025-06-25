package com.jobquest.backend.controller;

import com.jobquest.backend.entity.Job;
import com.jobquest.backend.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*") // Allow all origins - adjust for production
public class JobController {
    
    @Autowired
    private JobRepository jobRepository;
    
    // GET all jobs
    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs() {
        try {
            List<Job> jobs = jobRepository.findAll();
            System.out.println("Retrieved " + jobs.size() + " jobs from database");
            return new ResponseEntity<>(jobs, HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("Error retrieving jobs: " + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // GET job by ID
    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id) {
        try {
            Optional<Job> jobData = jobRepository.findById(id);
            
            if (jobData.isPresent()) {
                return new ResponseEntity<>(jobData.get(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            System.err.println("Error retrieving job by ID: " + e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // POST create new job
    @PostMapping
    public ResponseEntity<Job> createJob(@Valid @RequestBody Job job) {
        try {
            System.out.println("Creating job: " + job.toString());
            Job savedJob = jobRepository.save(job);
            System.out.println("Job saved successfully with ID: " + savedJob.getId());
            return new ResponseEntity<>(savedJob, HttpStatus.CREATED);
        } catch (Exception e) {
            System.err.println("Error creating job: " + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    // PUT update job
    @PutMapping("/{id}")
    public ResponseEntity<Job> updateJob(@PathVariable Long id, @Valid @RequestBody Job jobDetails) {
        try {
            Optional<Job> jobData = jobRepository.findById(id);
            
            if (jobData.isPresent()) {
                Job job = jobData.get();
                job.setJobTitle(jobDetails.getJobTitle());
                job.setCompany(jobDetails.getCompany());
                job.setStatus(jobDetails.getStatus());
                
                Job updatedJob = jobRepository.save(job);
                System.out.println("Job updated successfully: " + updatedJob.toString());
                return new ResponseEntity<>(updatedJob, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            System.err.println("Error updating job: " + e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // DELETE job
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteJob(@PathVariable Long id) {
        try {
            if (jobRepository.existsById(id)) {
                jobRepository.deleteById(id);
                System.out.println("Job deleted successfully with ID: " + id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            System.err.println("Error deleting job: " + e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}