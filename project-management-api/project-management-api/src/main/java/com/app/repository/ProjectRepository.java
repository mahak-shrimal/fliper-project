package com.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
