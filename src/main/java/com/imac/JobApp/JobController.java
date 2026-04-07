package com.imac.JobApp;

import com.imac.JobApp.model.JobPost;
import com.imac.JobApp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class JobController {

    @Autowired
    private JobService service;

    @GetMapping({"/","home"})
     public String Home (){
         return "home";
     }
    @GetMapping ("addjob")
    public String addJob (){
        return "addjob";
    }

    @PostMapping ("handleForm")
    public String handelForm (JobPost jobPost){
        service.addJob(jobPost);
        return "success";
    }

    @GetMapping("viewalljobs")
    public String viewJobs(Model m){
        List<JobPost> jobs = service.getAllJobs();
        m.addAttribute ("jobPosts",jobs);
        return "viewalljobs";
    }


}
