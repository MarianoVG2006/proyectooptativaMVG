package com.example.proyectooptativaMVG.controller.converter;

import org.springframework.stereotype.Component;

import com.example.proyectooptativaMVG.controller.dto.DevelopersDto;
import com.example.proyectooptativaMVG.persistence.model.Developers;

@Component
public class DevelopersConverter {

    public DevelopersDto convertToDto(Developers developers) {

        DevelopersDto developersDto = new DevelopersDto();

        developersDto.setDevId(developers.getDevId());
        developersDto.setDevName(developers.getDevName());
        developersDto.setDevSurname(developers.getDevSurname());
        developersDto.setEmail(developers.getEmail());
        developersDto.setGithubUrl(developers.getGithubUrl());
        developersDto.setLinkedinUrl(developers.getLinkedinUrl());

        return developersDto;
    }

    public Developers convertToEntity(DevelopersDto developersDto) {

        Developers developers = new Developers();

        developers.setDevId(developersDto.getDevId());
        developers.setDevName(developersDto.getDevName());
        developers.setDevSurname(developersDto.getDevSurname());
        developers.setEmail(developersDto.getEmail());
        developers.setGithubUrl(developersDto.getGithubUrl());
        developers.setLinkedinUrl(developersDto.getLinkedinUrl());

        return developers;
    }
}
