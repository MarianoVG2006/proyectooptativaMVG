package com.example.proyectooptativaMVG.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.proyectooptativaMVG.controller.converter.TechnologiesConverter;
import com.example.proyectooptativaMVG.controller.dto.TechnologiesDto;
import com.example.proyectooptativaMVG.persistence.model.Technologies;
import com.example.proyectooptativaMVG.service.TechnologiesService;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

// Controlador que recibe las peticiones de tecnologías.
@RestController 
@CrossOrigin 
@AllArgsConstructor 
@RequestMapping ("/api/v1/technologies")
public class TechnologiesController {

    // Conversor entre entidades y DTO.
    TechnologiesConverter technologiesConverter;

    // Servicio que contiene la lógica de tecnologías.
    TechnologiesService technologiesService;

    // Endpoint para crear una tecnología.
    @PostMapping
    public ResponseEntity<TechnologiesDto> createTechnologies(@RequestBody TechnologiesDto technologiesDto) {

        // Convierte los datos recibidos en una entidad.
        Technologies technologies = technologiesConverter.convertToEntity(technologiesDto);

        // Guarda la tecnología en la base de datos.
        Technologies savedTechnologies = technologiesService.createTechnologies(technologies);

        // Devuelve la tecnología creada con código 201.
        return ResponseEntity.status(HttpStatus.CREATED).body(technologiesConverter.convertToDto(savedTechnologies));
    }

    // Endpoint para eliminar una tecnología por su ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTechnologies(@PathVariable Long id) {

        // Llama al servicio para eliminar la tecnología.
        technologiesService.deleteTechnologies(id);

        // Devuelve 204 indicando que se ha eliminado correctamente.
        return ResponseEntity.noContent().build();

    }

}

