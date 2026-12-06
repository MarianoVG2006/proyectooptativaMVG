package com.example.proyectooptativaMVG.service;

import com.example.proyectooptativaMVG.persistence.model.Developers;

import java.util.List;
import com.example.proyectooptativaMVG.controller.dto.DevelopersDto;

public interface DevelopersService {
    Developers createDevelopers(Developers developers);
    void deleteDevelopers(Long devId);
    List<DevelopersDto> getDevelopersRanking();
    
}
