package com.example.proyectooptativaMVG.service;

import java.util.List;

import com.example.proyectooptativaMVG.persistence.model.Projects;

public interface ProjectsService {

    List<Projects> getAllProjects();

    List<Projects> getProjectByWordProjects(String wordProjects);

    List<Projects> getProjectsByStatus(Long statusId);

    Projects createProject(Projects project);

    Projects updateProject(Long projectId, Projects project);

    void deleteProject(Long projectId);

    Projects assignDeveloperToProject(Long projectId, Long devId);
}

