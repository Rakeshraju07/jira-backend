package com.jira.jira.service;

import com.jira.jira.model.Project;
import com.jira.jira.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    // create project
    public Project saveProject(Project project) {
        return projectRepository.save(project);
    }

    // get all projects
    public List<Project> getProjects() {
        return projectRepository.findAll();
    }

    // get project by id
    public Project getProjectById(Long id) {
        return projectRepository.findById(id).orElseThrow();
    }

    // update project
    public Project updateProject(Long id, Project updatedProject) {
        Project project = projectRepository.findById(id).orElseThrow();

        project.setName(updatedProject.getName());
        project.setDescription(updatedProject.getDescription());

        return projectRepository.save(project);
    }

    // delete project
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }
}