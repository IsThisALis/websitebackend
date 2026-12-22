package com.isthisalis.website.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.isthisalis.website.dto.ProjectDTO;
import com.isthisalis.website.entity.Project;
import com.isthisalis.website.repository.ProjectRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjectsService {
    
    private final ProjectRepository repository;


    @Transactional(readOnly = true)
    public ProjectDTO getProject(long id) {
        Project project = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return ProjectDTO.wrap(project);
    }


    @Transactional(readOnly = true)
    public List<ProjectDTO> getProjects() {
        return repository.findAll().stream().map(ProjectDTO::wrap).toList();
    }


    public void deleteProject(long id) {
        repository.deleteById(id);
    }


    public void deleteProjects() {
        repository.deleteAll();
    }


    public void editProject(long id, ProjectDTO projectDTO) {
        Project project = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        project.setName(projectDTO.name());
        project.setDescription(projectDTO.description());
        project.setTechstack(projectDTO.techStack());
        project.setUrl(projectDTO.url());
    }


    public void createProject(ProjectDTO projectDTO) {
        repository.save(Project.wrap(projectDTO));
    }
}
