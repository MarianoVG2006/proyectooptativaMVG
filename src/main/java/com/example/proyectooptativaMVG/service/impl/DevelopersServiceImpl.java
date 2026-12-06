package com.example.proyectooptativaMVG.service.impl;

import org.springframework.stereotype.Service;

import com.example.proyectooptativaMVG.persistence.model.Developers;
import com.example.proyectooptativaMVG.persistence.repository.DevelopersRepository;
import com.example.proyectooptativaMVG.service.DevelopersService;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class DevelopersServiceImpl implements DevelopersService {

    DevelopersRepository developersRepository;

    @Override
    public Developers createDevelopers(Developers developers) {
        return developersRepository.save(developers);
    }

    @Override
    public void deleteDevelopers(Long devId) {
        developersRepository.deleteById(devId);
    }
    
}
