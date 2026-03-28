package com.rupesh.jobapp.controller;

import org.springframework.web.bind.annotation.RestController;

import com.rupesh.jobapp.model.Jobs;
import com.rupesh.jobapp.service.JobService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class JobController {
    @Autowired
    private JobService service;
      public JobService getService() {
        return service;
    }

    public void setService(JobService service) {
        this.service = service;
    }
    

    @GetMapping(path="/",produces ="application/json" )
    public String getMethodName() {
        return "Hello World";
    }

    @GetMapping("/jobs")
    public List<Jobs>getAllJobs(){
        return service.getAllJobs();
    }

    @PostMapping("/jobs")
    public void postJob(@RequestBody Jobs jobs){
        service.addJob(jobs);
    }

   @PutMapping("/jobs/{job_id}")
   public void updateJobs(@PathVariable int job_id,@RequestBody Jobs job){
        service.updateJob(job_id,job);
        

   }
   @DeleteMapping("/jobs/{job_id}")
   public void deleteJobs(@PathVariable int job_id){
    service.deleteJob(job_id);
   }

  
    
    
}
