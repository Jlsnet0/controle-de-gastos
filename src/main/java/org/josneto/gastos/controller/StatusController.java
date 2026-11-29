package org.josneto.gastos.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class StatusController {

    @GetMapping("/status")
    public Map<String, String> status(){
        return Map.of("Mensagem", "API no ar");
    }
}
