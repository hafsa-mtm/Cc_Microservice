package com.example.equipe_service.controller;

import com.example.equipe_service.entity.Equipe;
import com.example.equipe_service.repo.EquipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Api {
    @Autowired
    private EquipeRepository equipeRepository;
    @GetMapping
    public List<Equipe> findAll() {
        return equipeRepository.findAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Equipe> findById(@PathVariable int id) {
        return equipeRepository.findById(id);
    }
    @PostMapping
    public Equipe save(@RequestBody Equipe equipe) {
        return equipeRepository.save(equipe);
    }
    @PutMapping("/{id}")
    public Equipe update(@PathVariable int id, @RequestBody Equipe equipe) {
        return equipeRepository.save(equipe);
    }
    @DeleteMapping("/{id}")
    public Equipe deleteById(@PathVariable int id) {
        return equipeRepository.deleteById(id);
         }
}
