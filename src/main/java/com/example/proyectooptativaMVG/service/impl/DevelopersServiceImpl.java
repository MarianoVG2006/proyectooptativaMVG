package com.example.proyectooptativaMVG.service.impl;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import com.example.proyectooptativaMVG.controller.dto.DevelopersDto;
import com.example.proyectooptativaMVG.persistence.repository.ProjectsRepository;
import com.example.proyectooptativaMVG.persistence.model.Developers;
import com.example.proyectooptativaMVG.persistence.repository.DevelopersRepository;
import com.example.proyectooptativaMVG.service.DevelopersService;

import lombok.AllArgsConstructor;

// Indica que esta clase contiene la lógica de los desarrolladores.
@Service 
@AllArgsConstructor 
public class DevelopersServiceImpl implements DevelopersService {

    // Repositorios para gestionar desarrolladores y consultar proyectos.
    DevelopersRepository developersRepository;
    ProjectsRepository projectsRepository;

    // Guarda un nuevo desarrollador en la base de datos.
    @Override
    public Developers createDevelopers(Developers developers) {
        return developersRepository.save(developers);
    }

    // Elimina un desarrollador por su ID.
    @Override
    public void deleteDevelopers(Long devId) {
        developersRepository.deleteById(devId);
    }

    // Obtiene el ranking de desarrolladores según sus proyectos.
    @Override
    public List<DevelopersDto> getDevelopersRanking() {

        // Obtiene todos los desarrolladores.
        List<Developers> developers = developersRepository.findAll();

        // Lista donde guardaremos los resultados del ranking.
        List<DevelopersDto> ranking = new ArrayList<>();

        // Recorre todos los desarrolladores.
        for (Developers developer : developers) {

            // Crea un DTO para mostrar los datos del desarrollador.
            DevelopersDto dto = new DevelopersDto();

            // Copia los datos del desarrollador al DTO.
            dto.setDevId(developer.getDevId());
            dto.setDevName(developer.getDevName());
            dto.setDevSurname(developer.getDevSurname());
            dto.setEmail(developer.getEmail());
            dto.setLinkedinUrl(developer.getLinkedinUrl());
            dto.setGithubUrl(developer.getGithubUrl());

            // Cuenta cuántos proyectos tiene asignados.
            Long projectCount = projectsRepository.countByDevelopers_DevId(developer.getDevId());

            dto.setProjectCount(projectCount);

            // Añade el desarrollador al ranking.
            ranking.add(dto);
        }

        // Ordena el ranking de mayor a menor número de proyectos.
        ranking.sort((d1, d2) -> d2.getProjectCount().compareTo(d1.getProjectCount()));

        return ranking;
    }

}