package com.example.equipe_service.client;

import com.example.equipe_service.dto.RequestDTO;
import com.example.equipe_service.dto.ResponseDTO;
import com.example.equipe_service.entity.Equipe;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "Player" , url = "https://localhost 8081")
public interface RestFeignPlayer {
    @GetMapping("/v1/players/{id}")
    RequestDTO getPlayer(@PathVariable("id") long id);
}
