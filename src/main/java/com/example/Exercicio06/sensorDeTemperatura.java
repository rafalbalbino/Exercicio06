package com.example.Exercicio06;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class sensorDeTemperatura {
    @PostMapping("/sensor")
    public String capturarTemperatura (@RequestBody double temperatura){
        if (temperatura > 30){
            return " Alerta de Sistema: Temperatura de " + temperatura + " °C acima do limite!";
        }
        return "Dados do sensor registrados: " + temperatura + "°C.";
    }

}
