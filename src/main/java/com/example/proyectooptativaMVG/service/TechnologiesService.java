package com.example.proyectooptativaMVG.service;

import com.example.proyectooptativaMVG.persistence.model.Technologies;

public interface TechnologiesService {
    Technologies createTechnologies(Technologies technologies);
    void deleteTechnologies(Long techId);
}
