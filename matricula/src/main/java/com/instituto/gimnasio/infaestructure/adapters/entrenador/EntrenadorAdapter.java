package com.instituto.gimnasio.infaestructure.adapters.entrenador;

import com.instituto.gimnasio.domain.model.entrenador.Entrenador;
import com.instituto.gimnasio.domain.model.entrenador.EntrenadorRepository;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class EntrenadorAdapter implements EntrenadorRepository {

    private final RestTemplate restTemplate;

    public EntrenadorAdapter(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public Entrenador findById(String uid) {
        String url = "http://localhost:8082/api/v1/instituto/personal/" + uid;
        EntrenadorData entrenadorData = restTemplate.getForObject(url, EntrenadorData.class);
        return EntrenadorMapper.MAPPER.toModel(entrenadorData);
    }
}
