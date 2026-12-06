package com.example.proyectooptativaMVG.service;

import com.example.proyectooptativaMVG.persistence.model.Developers;

public interface DevelopersService {
    Developers createDevelopers(Developers developers);
    void deleteDevelopers(Long devId);
}
