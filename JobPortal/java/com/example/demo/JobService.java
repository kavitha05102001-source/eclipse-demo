package com.example.demo;



	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

import com.example.demo.UserRepository.ApplicationRepository;
import com.example.demo.UserRepository.JobRepository;

import java.util.List;

	@Service
	public class JobService {

	    @Autowired
	    private JobRepository jobRepo;

	    @Autowired
	    private ApplicationRepository appRepo;

	    public Job postJob(Job job) {
	        return jobRepo.save(job);
	    }

	    public List<Job> getAllJobs() {
	        return jobRepo.findAll();
	    }

	    public String applyJob(Application app) {
	      // app.setStatus("APPLIED");
	        appRepo.save(app);
	        return "Applied Successfully!";
	    }
	}


