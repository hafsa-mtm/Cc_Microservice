package com.example.equipe_service.entity;

import com.ctc.wstx.evt.WstxEventReader;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Equipe {
    @id
    @GeneratedValue
    private int id;
    private String num_serie;
    private String code;
    private String labelle;
    private int id_player;
}
