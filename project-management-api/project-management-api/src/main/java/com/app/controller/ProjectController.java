package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.app.entity.Project;
import com.app.service.ProjectService;

@RestController
@CrossOrigin("*")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    
    @PostMapping("/addproject")
    public ResponseEntity<?> addProject(
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam String imageUrl) {

        return projectService.addProject(name, description, imageUrl);
    }

    
    @GetMapping("/getallprojects")
    public ResponseEntity<?> getAllProjects() {
        return projectService.getAllProjects();
    }
}
