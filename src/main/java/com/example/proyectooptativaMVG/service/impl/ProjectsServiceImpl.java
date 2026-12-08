package com.example.proyectooptativaMVG.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.example.proyectooptativaMVG.persistence.model.Projects;
import com.example.proyectooptativaMVG.persistence.model.Status;
import com.example.proyectooptativaMVG.persistence.model.Technologies;
import com.example.proyectooptativaMVG.persistence.model.Developers;

import com.example.proyectooptativaMVG.persistence.repository.ProjectsRepository;
import com.example.proyectooptativaMVG.persistence.repository.StatusRepository;
import com.example.proyectooptativaMVG.persistence.repository.TechnologiesRepository;
import com.example.proyectooptativaMVG.persistence.repository.DevelopersRepository;

import com.example.proyectooptativaMVG.service.ProjectsService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProjectsServiceImpl implements ProjectsService {

    private final ProjectsRepository projectsRepository;
    private final StatusRepository statusRepository;
    private final TechnologiesRepository technologiesRepository;
    private final DevelopersRepository developersRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Projects> getAllProjects() {
        return projectsRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Projects> getProjectByWordProjects(String wordProjects) {
        return projectsRepository.findByProjectNameContainingIgnoreCase(wordProjects);
    }

    @Override
    @Transactional
    public Projects createProject(Projects project) {

        resolveRelations(project);

        return projectsRepository.save(project);
    }

    @Override
    @Transactional
    public Projects updateProject(Long projectId, Projects project) {

        Projects existingProject = projectsRepository.findById(projectId).orElseThrow(() -> new RuntimeException("Project not found with id: " + projectId));

        resolveRelations(project);

        existingProject.setProjectName(project.getProjectName());
        existingProject.setDescription(project.getDescription());
        existingProject.setStartDate(project.getStartDate());
        existingProject.setEndDate(project.getEndDate());
        existingProject.setPicture(project.getPicture());

        if (project.getStatus() != null) {
            existingProject.setStatus(project.getStatus());
        }

        if (project.getTechnologies() != null) {
            existingProject.setTechnologies(project.getTechnologies());
        }

        if (project.getDevelopers() != null) {
            existingProject.setDevelopers(project.getDevelopers());
        }

        return projectsRepository.save(existingProject);
    }

    @Override
    public void deleteProject(Long projectId) {
        projectsRepository.deleteById(projectId);
    }

    private void resolveRelations(Projects project) {

        // Buscar el estado existente
        if (project.getStatus() != null) {

            Long statusId = project.getStatus().getStatusId();

            Status status = statusRepository.findById(statusId)
                    .orElseThrow(() -> new RuntimeException("Status not found with id: " + statusId));

            project.setStatus(status);
        }

        // Buscar las tecnologias existentes
        if (project.getTechnologies() != null) {

            List<Technologies> technologies = new ArrayList<>();

            for (Technologies technology : project.getTechnologies()) {

                Long techId = technology.getTechId();

                Technologies existingTechnology = technologiesRepository.findById(techId)
                        .orElseThrow(() -> new RuntimeException("Technology not found with id: " + techId));

                technologies.add(existingTechnology);
            }

            project.setTechnologies(technologies);
        }

        // Buscar los desarrolladores existentes
        if (project.getDevelopers() != null) {

            List<Developers> developers = new ArrayList<>();

            for (Developers developer : project.getDevelopers()) {

                Long devId = developer.getDevId();

                Developers existingDeveloper = developersRepository.findById(devId)
                        .orElseThrow(() -> new RuntimeException("Developer not found with id: " + devId));

                developers.add(existingDeveloper);
            }

            project.setDevelopers(developers);
        }
    }


@Override
@Transactional(readOnly = true)
public List<Projects> getProjectsByStatus(Long statusId) {

    if (!statusRepository.existsById(statusId)) {
        throw new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Status not found with id: " + statusId
        );
    }

    List<Projects> projects =
            projectsRepository.findByStatus_StatusId(statusId);

    // Inicializamos los desarrolladores antes de cerrar la transacción.
    projects.forEach(project -> project.getDevelopers().size());

    return projects;
}

@Override
@Transactional
public Projects assignDeveloperToProject(Long projectId, Long devId) {

    Projects project = projectsRepository.findById(projectId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Projecto no encontrado con esta id: " + projectId));

    Developers developer = developersRepository.findById(devId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Developer no encontrado con esta id: " + devId));

    if (project.getDevelopers() == null) {
        project.setDevelopers(new ArrayList<>());
    }

    boolean alreadyAssigned = project.getDevelopers().stream().anyMatch(existing -> existing.getDevId().equals(devId));

    if (!alreadyAssigned) {
        project.getDevelopers().add(developer);
    }

    return projectsRepository.save(project);
}

}
