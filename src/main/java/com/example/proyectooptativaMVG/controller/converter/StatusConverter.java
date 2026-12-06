package com.example.proyectooptativaMVG.controller.converter;

import org.springframework.stereotype.Component;

import com.example.proyectooptativaMVG.controller.dto.StatusDto;
import com.example.proyectooptativaMVG.persistence.model.Status;

@Component
public class StatusConverter {

    public StatusDto convertToDto(Status status) {

        StatusDto statusdto = new StatusDto();

        statusdto.setStatusId(status.getStatusId());
        statusdto.setStatusName(status.getStatusName());

        return statusdto;
    }

    public Status convertToEntity(StatusDto statusDto) {

        Status status = new Status();

        status.setStatusId(statusDto.getStatusId());
        status.setStatusName(statusDto.getStatusName());

        return status;
    }
}
