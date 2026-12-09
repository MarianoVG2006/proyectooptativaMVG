package com.example.proyectooptativaMVG.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.proyectooptativaMVG.persistence.model.Projects;

// Repositorio para acceder a los proyectos de la base de datos.
public interface ProjectsRepository extends JpaRepository<Projects, Long> {

    // Obtiene todos los proyectos junto con sus desarrolladores y estado.
    @Override
    @EntityGraph(attributePaths = {"developers", "status"})
    List<Projects> findAll();

    // Busca proyectos por nombre sin distinguir mayúsculas y minúsculas.
    @EntityGraph(attributePaths = {"developers", "status"})
    List<Projects> findByProjectNameContainingIgnoreCase(String projectName);

    // Busca los proyectos que pertenecen a un estado concreto.
    @EntityGraph(attributePaths = {"status", "technologies"})
    List<Projects> findByStatus_StatusId(Long statusId);

    // Cuenta cuántos proyectos tiene asignados un desarrollador.
    Long countByDevelopers_DevId(Long devId);

}
