package com.example.equipe_service.mapper;

import com.example.equipe_service.dto.RequestDTO;
import com.example.equipe_service.dto.ResponseDTO;
import com.example.equipe_service.entity.Equipe;
import org.springframework.beans.BeanUtils;

public class EquipeMapper {
    public Equipe TOEntity(RequestDTO dto) {
        Equipe equipe = new Equipe();
        BeanUtils.copyProperties(dto, equipe);
        return equipe;
    }
    public ResponseDTO responseEntityToDTO(Equipe equipe) {
        ResponseDTO dto = new ResponseDTO();
        BeanUtils.copyProperties(equipe, dto);
        return dto;
    }
}
