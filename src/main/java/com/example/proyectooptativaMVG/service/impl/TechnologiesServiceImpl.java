package com.example.proyectooptativaMVG.service.impl;


import org.springframework.stereotype.Service;

import com.example.proyectooptativaMVG.persistence.model.Technologies;
import com.example.proyectooptativaMVG.persistence.repository.TechnologiesRepository;
import com.example.proyectooptativaMVG.service.TechnologiesService;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class TechnologiesServiceImpl implements TechnologiesService {
    
    TechnologiesRepository technologiesRepository;

    @Override 
    public Technologies createTechnologies(Technologies technologies){
        return technologiesRepository.save(technologies);
    }

    @Override 
    public void deleteTechnologies(Long techId){
        technologiesRepository.deleteById(techId);
    }

}
