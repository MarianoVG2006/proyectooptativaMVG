package com.example.proyectooptativaMVG.service.impl;

import org.springframework.stereotype.Service;

import com.example.proyectooptativaMVG.persistence.repository.StatusRepository;
import com.example.proyectooptativaMVG.service.StatusService;
import com.example.proyectooptativaMVG.persistence.model.Status;
import lombok.AllArgsConstructor;

// Indica que esta clase contiene la lógica de negocio.
@Service 
@AllArgsConstructor 
public class StatusServiceImpl implements StatusService {

    // Repositorio para consultar los estados en la base de datos.
    StatusRepository statusRepository;

    // Busca un estado por su ID.
    @Override 
    public Status getStatusById(Long id){
        // Si no existe, lanza un error indicando que no se ha encontrado.
        return statusRepository.findById(id).orElseThrow(() -> new RuntimeException("Status con id: "+id+" no encontrado"));
    }

}
