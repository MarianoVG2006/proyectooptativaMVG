package com.example.proyectooptativaMVG.controller.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data 
public class ProjectsDto {
    
    private Long projectId;
    private String projectName;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String picture;
    private StatusDto statusdto;
    private List<TechnologiesDto> technologies;
    private List<DevelopersDto> developers;
}
