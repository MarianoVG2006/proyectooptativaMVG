package com.example.proyectooptativaMVG.controller.dto;

import lombok.Data;

@Data
public class DevelopersDto {

    private Long devId;
    private String devName;
    private String devSurname;
    private String email;
    private String linkedinUrl;
    private String githubUrl;
    private Long projectCount;
}
