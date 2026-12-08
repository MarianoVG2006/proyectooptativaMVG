package com.example.proyectooptativaMVG.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.proyectooptativaMVG.persistence.model.Projects;

public interface ProjectsRepository extends JpaRepository<Projects, Long> {

    @Override
    @EntityGraph(attributePaths = {"developers", "status"})
    List<Projects> findAll();

    @EntityGraph(attributePaths = {"developers", "status"})
    List<Projects> findByProjectNameContainingIgnoreCase(String projectName);

    @EntityGraph(attributePaths = {"status", "technologies"})
    List<Projects> findByStatus_StatusId(Long statusId);

    Long countByDevelopers_DevId(Long devId);

}
