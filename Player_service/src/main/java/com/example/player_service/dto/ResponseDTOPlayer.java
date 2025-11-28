package com.example.player_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseDTOPlayer {
    private String nom;
    private String position;
    private String salaire;
    private int buts;
}
