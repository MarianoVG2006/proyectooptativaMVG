package com.example.proyectooptativaMVG.controller.converter;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.proyectooptativaMVG.controller.dto.ProjectsDto;
import com.example.proyectooptativaMVG.controller.dto.TechnologiesDto;
import com.example.proyectooptativaMVG.controller.dto.DevelopersDto;

import com.example.proyectooptativaMVG.persistence.model.Projects;
import com.example.proyectooptativaMVG.persistence.model.Technologies;
import com.example.proyectooptativaMVG.persistence.model.Developers;

import lombok.AllArgsConstructor;

// Permite que Spring utilice esta clase como componente.
@Component
@AllArgsConstructor
public class ProjectsConverter {

    // Conversores para transformar los datos relacionados.
    private final StatusConverter statusConverter;
    private final TechnologiesConverter technologiesConverter;
    private final DevelopersConverter developersConverter;

    // Convierte una entidad Projects en un ProjectsDto.
    public ProjectsDto convertToDto(Projects projects) {

        ProjectsDto dto = new ProjectsDto();

        // Copia los datos básicos del proyecto.
        dto.setProjectId(projects.getProjectId());
        dto.setProjectName(projects.getProjectName());
        dto.setDescription(projects.getDescription());
        dto.setStartDate(projects.getStartDate());
        dto.setEndDate(projects.getEndDate());
        dto.setPicture(projects.getPicture());

        // Convierte el estado del proyecto.
        if (projects.getStatus() != null) {
            dto.setStatusdto(
                statusConverter.convertToDto(projects.getStatus())
            );
        }

        // Convierte la lista de tecnologías.
        if (projects.getTechnologies() != null) {

            List<TechnologiesDto> technologiesDto = new ArrayList<>();

            for (Technologies technology : projects.getTechnologies()) {
                technologiesDto.add(technologiesConverter.convertToDto(technology));
            }

            dto.setTechnologies(technologiesDto);
        }

        // Convierte la lista de desarrolladores.
        if (projects.getDevelopers() != null) {

            List<DevelopersDto> developersDto = new ArrayList<>();

            for (Developers developer : projects.getDevelopers()) {
                developersDto.add(developersConverter.convertToDto(developer));
            }

            dto.setDevelopers(developersDto);
        }

        return dto;
    }

    // Convierte un ProjectsDto en una entidad Projects.
    public Projects convertToEntity(ProjectsDto dto) {

        Projects projects = new Projects();

        // Copia los datos básicos del DTO a la entidad.
        projects.setProjectId(dto.getProjectId());
        projects.setProjectName(dto.getProjectName());
        projects.setDescription(dto.getDescription());
        projects.setStartDate(dto.getStartDate());
        projects.setEndDate(dto.getEndDate());
        projects.setPicture(dto.getPicture());

        // Convierte el estado a entidad.
        if (dto.getStatusdto() != null) {
            projects.setStatus(statusConverter.convertToEntity(dto.getStatusdto()));
        }

        // Convierte la lista de tecnologías a entidades.
        if (dto.getTechnologies() != null) {

            List<Technologies> technologies = new ArrayList<>();

            for (TechnologiesDto technologyDto : dto.getTechnologies()) {
                technologies.add(technologiesConverter.convertToEntity(technologyDto));
            }

            projects.setTechnologies(technologies);
        }

        // Convierte la lista de desarrolladores a entidades.
        if (dto.getDevelopers() != null) {

            List<Developers> developers = new ArrayList<>();

            for (DevelopersDto developerDto : dto.getDevelopers()) {
                developers.add(developersConverter.convertToEntity(developerDto));
            }

            projects.setDevelopers(developers);
        }

        return projects;
    }
}
