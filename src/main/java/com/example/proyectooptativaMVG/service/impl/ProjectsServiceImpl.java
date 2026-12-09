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

// Indica que esta clase contiene la lógica de los proyectos.
@Service
@AllArgsConstructor
public class ProjectsServiceImpl implements ProjectsService {

    // Repositorios necesarios para trabajar con los datos.
    private final ProjectsRepository projectsRepository;
    private final StatusRepository statusRepository;
    private final TechnologiesRepository technologiesRepository;
    private final DevelopersRepository developersRepository;

    // Obtiene todos los proyectos.
    @Override
    @Transactional(readOnly = true)
    public List<Projects> getAllProjects() {
        return projectsRepository.findAll();
    }

    // Busca proyectos cuyo nombre contenga una palabra.
    @Override
    @Transactional(readOnly = true)
    public List<Projects> getProjectByWordProjects(String wordProjects) {
        return projectsRepository.findByProjectNameContainingIgnoreCase(wordProjects);
    }

    // Crea un proyecto y guarda sus relaciones.
    @Override
    @Transactional
    public Projects createProject(Projects project) {

        resolveRelations(project);

        return projectsRepository.save(project);
    }

    // Actualiza los datos de un proyecto existente.
    @Override
    @Transactional
    public Projects updateProject(Long projectId, Projects project) {

        // Busca el proyecto por su ID.
        Projects existingProject = projectsRepository.findById(projectId).orElseThrow(() -> new RuntimeException("Project not found with id: " + projectId));

        // Comprueba las relaciones antes de actualizar.
        resolveRelations(project);

        // Actualiza los datos básicos.
        existingProject.setProjectName(project.getProjectName());
        existingProject.setDescription(project.getDescription());
        existingProject.setStartDate(project.getStartDate());
        existingProject.setEndDate(project.getEndDate());
        existingProject.setPicture(project.getPicture());

        // Actualiza el estado si se ha enviado.
        if (project.getStatus() != null) {
            existingProject.setStatus(project.getStatus());
        }

        // Actualiza las tecnologías si se han enviado.
        if (project.getTechnologies() != null) {
            existingProject.setTechnologies(project.getTechnologies());
        }

        // Actualiza los desarrolladores si se han enviado.
        if (project.getDevelopers() != null) {
            existingProject.setDevelopers(project.getDevelopers());
        }

        return projectsRepository.save(existingProject);
    }

    // Elimina un proyecto por su ID.
    @Override
    public void deleteProject(Long projectId) {
        projectsRepository.deleteById(projectId);
    }

    // Comprueba que el estado, las tecnologías y los desarrolladores existen.
    private void resolveRelations(Projects project) {

        // Busca el estado existente.
        if (project.getStatus() != null) {

            Long statusId = project.getStatus().getStatusId();

            Status status = statusRepository.findById(statusId)
            .orElseThrow(() -> new RuntimeException("Status not found with id: " + statusId));

            project.setStatus(status);
        }

        // Busca las tecnologías existentes.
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

        // Busca los desarrolladores existentes.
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

    // Obtiene los proyectos que pertenecen a un estado.
    @Override
    @Transactional(readOnly = true)
    public List<Projects> getProjectsByStatus(Long statusId) {

        // Comprueba que el estado existe.
        if (!statusRepository.existsById(statusId)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Status not found with id: " + statusId
            );
        }

        // Busca los proyectos de ese estado.
        List<Projects> projects =
                projectsRepository.findByStatus_StatusId(statusId);

        // Inicializa los desarrolladores antes de cerrar la transacción.
        projects.forEach(project -> project.getDevelopers().size());

        return projects;
    }

    // Asigna un desarrollador existente a un proyecto.
    @Override
    @Transactional
    public Projects assignDeveloperToProject(Long projectId, Long devId) {

        // Comprueba que el proyecto existe.
        Projects project = projectsRepository.findById(projectId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Projecto no encontrado con esta id: " + projectId));

        // Comprueba que el desarrollador existe.
        Developers developer = developersRepository.findById(devId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Developer no encontrado con esta id: " + devId));

        // Crea la lista si todavía no existe.
        if (project.getDevelopers() == null) {
            project.setDevelopers(new ArrayList<>());
        }

        // Comprueba si el desarrollador ya está asignado.
        boolean alreadyAssigned = project.getDevelopers().stream().anyMatch(existing -> existing.getDevId().equals(devId));

        // Lo añade solamente si no estaba asignado.
        if (!alreadyAssigned) {
            project.getDevelopers().add(developer);
        }

        // Guarda los cambios.
        return projectsRepository.save(project);
    }

}
