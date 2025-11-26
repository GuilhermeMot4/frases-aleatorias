package com.mota.guilherme.frases.service;

import com.mota.guilherme.frases.dto.FraseDto;
import com.mota.guilherme.frases.model.Frase;
import com.mota.guilherme.frases.repository.FraseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FraseService {

    @Autowired
   FraseRepository fraseRepository;

    public FraseDto gerarFrases() {

        return converterDado(fraseRepository.obtemFraseAleatoria());

    }

    private FraseDto converterDado(Frase frase){
        return new FraseDto(frase.getTitulo(), frase.getFrase(), frase.getPoster(), frase.getPersonagem());
    }
}
