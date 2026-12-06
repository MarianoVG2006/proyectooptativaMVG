package com.example.proyectooptativaMVG.controller.converter;

import org.springframework.stereotype.Component;

import com.example.proyectooptativaMVG.controller.dto.TechnologiesDto;
import com.example.proyectooptativaMVG.persistence.model.Technologies;

@Component
public class TechnologiesConverter {

    public TechnologiesDto convertToDto(Technologies technologies) {

        TechnologiesDto technologiesDto = new TechnologiesDto();

        technologiesDto.setTechId(technologies.getTechId());
        technologiesDto.setTechName(technologies.getTechName());

        return technologiesDto;
    }

    public Technologies convertToEntity(TechnologiesDto technologiesDto) {

        Technologies technologies = new Technologies();

        technologies.setTechId(technologiesDto.getTechId());
        technologies.setTechName(technologiesDto.getTechName());

        return technologies;
    }
}
