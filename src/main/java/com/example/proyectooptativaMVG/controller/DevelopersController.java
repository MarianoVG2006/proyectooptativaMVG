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


@RestController 
@CrossOrigin 
@AllArgsConstructor 
@RequestMapping ("/api/v1/developers")
public class DevelopersController {

    DevelopersConverter developersConverter;

    DevelopersService developersService;

   @PostMapping
    public ResponseEntity<DevelopersDto> createDevelopers(@RequestBody DevelopersDto developersDto) {

    Developers developer = developersConverter.convertToEntity(developersDto);

    Developers savedDeveloper = developersService.createDevelopers(developer);

    return ResponseEntity.status(HttpStatus.CREATED).body(developersConverter.convertToDto(savedDeveloper));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {

    developersService.deleteDevelopers(id);

    return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }   

    @GetMapping("/ranking")
    public ResponseEntity<List<DevelopersDto>> getDevelopersRanking() {

    List<DevelopersDto> ranking = developersService.getDevelopersRanking();

    return ResponseEntity.status(HttpStatus.OK).body(ranking);
}
    
    


    
}

