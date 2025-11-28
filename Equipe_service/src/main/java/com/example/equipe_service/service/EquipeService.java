package com.example.equipe_service.service;

import com.example.equipe_service.entity.Equipe;
import com.example.equipe_service.repo.EquipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class EquipeService {
@Autowired
    EquipeRepository equipeRepository;
    public List<Equipe> findAll(){
        return equipeRepository.findAll();
    }
    public Equipe findById(Long id){
        return equipeRepository.findById(id).get();
    }
    public Equipe save(Equipe equipe) {
        return equipeRepository.save(equipe);
    }
    public Equipe update(Equipe equipe) {
        return equipeRepository.save(equipe);
    }
    public void deleteById(Long id){
        equipeRepository.deleteById(id);
    }
}
