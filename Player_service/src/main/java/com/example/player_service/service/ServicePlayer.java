package com.example.player_service.service;

import com.example.player_service.dto.ResponseDTOPlayer;
import com.example.player_service.entity.Player;
import com.example.player_service.repo.PlayerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicePlayer {
    @Autowired
    PlayerRepo playerRepo;
    public Player GETPlayerById(Long id) {
        return playerRepo.findById(id).orElse(null);
    }
    public Player save(Player player) {
        return playerRepo.save(player);
    }
    public List<Player> GETAllPlayers() {
        return playerRepo.findAll();
    }
    public Player updatePlayer(Player player) {
        return playerRepo.save(player);
    }
    public void deletePlayerById(Long id) {
        playerRepo.deleteById(id);
    }
}
