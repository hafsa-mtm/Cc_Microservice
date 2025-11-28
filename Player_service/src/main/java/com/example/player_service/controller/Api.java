package com.example.player_service.controller;

import com.example.player_service.entity.Player;
import com.example.player_service.repo.PlayerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Api {
    @Autowired
    private PlayerRepo playerRepo;
    @GetMapping("/{id}")
    public Player GETPlayerById(@PathVariable int id)
    {
         return playerRepo.findById(id).orElse(null);
    }
    @PostMapping
    public Player save(@PathVariable long id, @RequestBody Player player)
        {
        return playerRepo.save(player);
        }
    @GetMapping()
    public List<Player> GETAllPlayers()
    {
        return playerRepo.findAll();
    }
    @PutMapping
    public Player updatePlayer()
    {
        return playerRepo.save(new Player());
    }
    @DeleteMapping("/{id}")
    public void deletePlayerById(@PathVariable int id,@RequestBody Player player)
    {
        return playerRepo.deleteById(id);
    }
    }

