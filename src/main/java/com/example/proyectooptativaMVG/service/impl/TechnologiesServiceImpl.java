package com.example.proyectooptativaMVG.service.impl;

import org.springframework.stereotype.Service;

import com.example.proyectooptativaMVG.persistence.model.Technologies;
import com.example.proyectooptativaMVG.persistence.repository.TechnologiesRepository;
import com.example.proyectooptativaMVG.service.TechnologiesService;

import lombok.AllArgsConstructor;

// Indica que esta clase contiene la lógica de negocio.
@Service 
@AllArgsConstructor 
public class TechnologiesServiceImpl implements TechnologiesService {

    // Repositorio para acceder a las tecnologías de la base de datos.
    TechnologiesRepository technologiesRepository;

    // Guarda una nueva tecnología en la base de datos.
    @Override 
    public Technologies createTechnologies(Technologies technologies){
        return technologiesRepository.save(technologies);
    }

    // Elimina una tecnología por su ID.
    @Override 
    public void deleteTechnologies(Long techId){
        technologiesRepository.deleteById(techId);
    }

}
