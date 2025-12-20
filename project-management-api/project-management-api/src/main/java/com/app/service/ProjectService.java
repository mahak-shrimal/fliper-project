package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.app.entity.Project;
import com.app.repository.ProjectRepository;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    public ResponseEntity<?> addProject(String name, String description, String imageUrl) {

        Project project = new Project();
        project.setName(name);
        project.setDescription(description);
        project.setImageUrl(imageUrl);

        Project savedProject = projectRepository.save(project);

        if (savedProject != null) {
            return ResponseEntity.status(HttpStatus.OK).body(savedProject);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Project add nahi hua");
        }
    }

    public ResponseEntity<?> getAllProjects() {

        List<Project> list = projectRepository.findAll();

        if (!list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK).body(list);
        } else {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("Koi project nahi mila");
        }
    }
}
