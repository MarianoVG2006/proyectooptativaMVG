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

@Service 
@AllArgsConstructor 
public class DevelopersServiceImpl implements DevelopersService {

    DevelopersRepository developersRepository;
    ProjectsRepository projectsRepository;

    @Override
    public Developers createDevelopers(Developers developers) {
        return developersRepository.save(developers);
    }

    @Override
    public void deleteDevelopers(Long devId) {
        developersRepository.deleteById(devId);
    }
   @Override
    public List<DevelopersDto> getDevelopersRanking() {

    List<Developers> developers = developersRepository.findAll();

    List<DevelopersDto> ranking = new ArrayList<>();

    for (Developers developer : developers) {

        DevelopersDto dto = new DevelopersDto();

        dto.setDevId(developer.getDevId());
        dto.setDevName(developer.getDevName());
        dto.setDevSurname(developer.getDevSurname());
        dto.setEmail(developer.getEmail());
        dto.setLinkedinUrl(developer.getLinkedinUrl());
        dto.setGithubUrl(developer.getGithubUrl());

        Long projectCount = projectsRepository.countByDevelopers_DevId(developer.getDevId());

        dto.setProjectCount(projectCount);

        ranking.add(dto);
    }

    ranking.sort((d1, d2) -> d2.getProjectCount().compareTo(d1.getProjectCount()));

    return ranking;
}
    
    
}
