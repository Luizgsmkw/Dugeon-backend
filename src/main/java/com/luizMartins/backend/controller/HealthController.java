package com.luizMartins.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public Map<String, Object> retornaStatus(){
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("status", "ok");
        return resposta;
    }
}
