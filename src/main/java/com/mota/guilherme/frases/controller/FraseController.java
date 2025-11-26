package com.mota.guilherme.frases.controller;

import com.mota.guilherme.frases.dto.FraseDto;
import com.mota.guilherme.frases.service.FraseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("series")
public class FraseController {

    @Autowired
    FraseService fraseService;

    @GetMapping("/frases")
    public FraseDto gerarFrases(){

        return fraseService.gerarFrases();

    }

}
