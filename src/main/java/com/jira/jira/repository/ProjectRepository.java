package com.jira.jira.repository;

import com.jira.jira.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    // find project by exact name
    Project findByName(String name);

    // search projects by name
    List<Project> findByNameContaining(String name);

}