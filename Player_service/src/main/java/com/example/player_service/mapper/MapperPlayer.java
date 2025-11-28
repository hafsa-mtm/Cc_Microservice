package com.example.player_service.mapper;

import com.example.player_service.dto.RequestDTOPlayer;
import com.example.player_service.dto.ResponseDTOPlayer;
import com.example.player_service.entity.Player;
import org.springframework.beans.BeanUtils;

public class MapperPlayer {

    public static Player TOEntity(RequestDTOPlayer dto) {
        Player player = new Player();
        BeanUtils.copyProperties(dto, player);
        return player;
    }
    public static ResponseDTOPlayer TODTO(Player player) {
    ResponseDTOPlayer dto = new ResponseDTOPlayer();
    BeanUtils.copyProperties(player, dto);
    return dto;
    }
}
