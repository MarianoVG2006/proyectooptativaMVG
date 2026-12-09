package com.example.proyectooptativaMVG.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.proyectooptativaMVG.controller.dto.DevelopersDto;

import com.example.proyectooptativaMVG.controller.converter.DevelopersConverter;
import com.example.proyectooptativaMVG.persistence.model.Developers;
import com.example.proyectooptativaMVG.service.DevelopersService;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

// Indica que esta clase controla las peticiones de desarrolladores.
@RestController 
@CrossOrigin 
@AllArgsConstructor 
@RequestMapping ("/api/v1/developers")
public class DevelopersController {

    // Conversor para transformar entidades y DTO.
    DevelopersConverter developersConverter;

    // Servicio que contiene la lógica de los desarrolladores.
    DevelopersService developersService;

    // Endpoint para crear un desarrollador.
    @PostMapping
    public ResponseEntity<DevelopersDto> createDevelopers(@RequestBody DevelopersDto developersDto) {

        // Convierte los datos recibidos en una entidad.
        Developers developer = developersConverter.convertToEntity(developersDto);

        // Guarda el desarrollador en la base de datos.
        Developers savedDeveloper = developersService.createDevelopers(developer);

        // Devuelve el desarrollador creado con código 201.
        return ResponseEntity.status(HttpStatus.CREATED).body(developersConverter.convertToDto(savedDeveloper));

    }

    // Endpoint para eliminar un desarrollador por su ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {

        developersService.deleteDevelopers(id);

        // Devuelve 204 cuando se elimina correctamente.
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }   

    // Endpoint para obtener el ranking de desarrolladores.
    @GetMapping("/ranking")
    public ResponseEntity<List<DevelopersDto>> getDevelopersRanking() {

        // Obtiene el ranking desde el servicio.
        List<DevelopersDto> ranking = developersService.getDevelopersRanking();

        // Devuelve la lista ordenada con código 200.
        return ResponseEntity.status(HttpStatus.OK).body(ranking);
    }

}

