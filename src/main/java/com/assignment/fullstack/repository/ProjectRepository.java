package com.assignment.fullstack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.assignment.fullstack.model.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
