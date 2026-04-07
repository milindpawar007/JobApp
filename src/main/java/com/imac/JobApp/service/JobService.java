package com.imac.JobApp.service;

import com.imac.JobApp.model.JobPost;

import java.util.List;

import com.imac.JobApp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JobService {

    @Autowired
    private JobRepo repo1;
    public void addJob(JobPost jobPost) {
        repo1.addJob(jobPost);
    }

    public List<JobPost> getAllJobs(){

         return repo1.getJobPosts();
    }
}
