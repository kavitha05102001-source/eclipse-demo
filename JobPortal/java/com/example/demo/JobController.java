package com.example.demo;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class JobController {
	
	    @Autowired
	    private JobService jobService;

	   
	    @PostMapping("/jobs")
	    public Job postJob(@RequestBody Job job) {
	        return jobService.postJob(job);
	    }

	    
	    @GetMapping("/jobs")
	    public List<Job> getJobs() {
	        return jobService.getAllJobs();
	    }

	   
	    @PostMapping("/apply")
	    public String apply(@RequestBody Application app) {
	        return jobService.applyJob(app);
	    }
	}


