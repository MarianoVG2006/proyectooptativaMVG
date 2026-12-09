package com.example.proyectooptativaMVG.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.proyectooptativaMVG.controller.converter.ProjectsConverter;
import com.example.proyectooptativaMVG.controller.dto.ProjectsDto;
import com.example.proyectooptativaMVG.persistence.model.Projects;
import com.example.proyectooptativaMVG.service.ProjectsService;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

// Indica que esta clase controla las peticiones de proyectos.
@RestController 
@RequestMapping ("/api/v1/projects")
@CrossOrigin 
@AllArgsConstructor 
public class ProjectsController {

    // Servicio que contiene la lógica de los proyectos.
    ProjectsService projectsService;

    // Conversor entre entidades y DTO.
    ProjectsConverter converter;

    // Endpoint para obtener todos los proyectos.
    @GetMapping
    public ResponseEntity<List<ProjectsDto>> getAllProjects(){

        // Obtiene los proyectos y convierte cada uno a DTO.
        return ResponseEntity.status(HttpStatus.OK).body(projectsService.getAllProjects().stream().map(converter::convertToDto).collect(Collectors.toList()));

    }

    // Endpoint para buscar proyectos por una palabra del nombre.
    @GetMapping("/{word}")
    public ResponseEntity<List<ProjectsDto>> getProjectsByWord(@PathVariable String word) {

        // Busca los proyectos y convierte los resultados a DTO.
        return ResponseEntity.status(HttpStatus.OK).body(projectsService.getProjectByWordProjects(word).stream().map(converter::convertToDto).toList());
    }

    // Endpoint para crear un proyecto.
    @PostMapping
    public ResponseEntity<ProjectsDto> createProject(@RequestBody ProjectsDto projectsDto) {

        // Convierte el DTO recibido en una entidad.
        Projects project = converter.convertToEntity(projectsDto);

        // Guarda el proyecto en la base de datos.
        Projects savedProject = projectsService.createProject(project);

        // Devuelve el proyecto creado con código 201.
        return ResponseEntity.status(HttpStatus.CREATED).body(converter.convertToDto(savedProject));
    }

    // Endpoint para actualizar un proyecto por su ID.
    @PutMapping("/{id}")
    public ResponseEntity<ProjectsDto> updateProject(@PathVariable Long id,@RequestBody ProjectsDto projectsDto) {

        // Convierte el DTO en una entidad.
        Projects project = converter.convertToEntity(projectsDto);

        // Actualiza el proyecto.
        Projects updatedProject = projectsService.updateProject(id, project);

        // Devuelve el proyecto actualizado con código 200.
        return ResponseEntity.status(HttpStatus.OK).body(converter.convertToDto(updatedProject));
    }

    // Endpoint para eliminar un proyecto por su ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {

        projectsService.deleteProject(id);

        // Devuelve 204 cuando se elimina correctamente.
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    // Endpoint para obtener proyectos según su estado.
    @GetMapping("/status/{statusId}")
    public ResponseEntity<List<ProjectsDto>> getProjectsByStatus(@PathVariable Long statusId) {

        // Busca los proyectos y convierte los resultados a DTO.
        List<ProjectsDto> projects = projectsService.getProjectsByStatus(statusId).stream().map(converter::convertToDto).toList();

        return ResponseEntity.status(HttpStatus.OK).body(projects);
    }

    // Endpoint para asignar un desarrollador a un proyecto.
    @PostMapping("/{projectId}/developers/{devId}")
    public ResponseEntity<ProjectsDto> assignDeveloperToProject(@PathVariable Long projectId,@PathVariable Long devId) {

        // Realiza la asignación del desarrollador.
        Projects savedProject = projectsService.assignDeveloperToProject(projectId, devId);

        // Devuelve el proyecto actualizado con código 201.
        return ResponseEntity.status(HttpStatus.CREATED).body(converter.convertToDto(savedProject));
    }

}

