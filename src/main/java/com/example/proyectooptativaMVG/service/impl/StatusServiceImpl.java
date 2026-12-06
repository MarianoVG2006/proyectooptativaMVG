package com.example.proyectooptativaMVG.service.impl;


import org.springframework.stereotype.Service;

import com.example.proyectooptativaMVG.persistence.repository.StatusRepository;
import com.example.proyectooptativaMVG.service.StatusService;
import com.example.proyectooptativaMVG.persistence.model.Status;
import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class StatusServiceImpl implements StatusService {

    StatusRepository statusRepository;

    @Override 
    public Status getStatusById(Long id){
        return statusRepository.findById(id).orElseThrow(() -> new RuntimeException("Status con id: "+id+" no encontrado"));
    }
   
    
}
