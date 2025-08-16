package com.instituto.gimnasio.infaestructure.adapters.cliente;

import com.instituto.gimnasio.domain.model.cliente.Cliente;
import com.instituto.gimnasio.domain.model.cliente.ClienteRepository;
import org.springframework.web.client.RestTemplate;

public class ClienteAdapter implements ClienteRepository {

    private final RestTemplate restTemplate;

    public ClienteAdapter(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public Cliente findById(String uid) {
        String url = "http://localhost:8081/api/v1/instituto/clientes/" + uid;
        ClienteData clienteData = restTemplate.getForObject(url, ClienteData.class);
        return ClienteMapper.MAPPER.toDomain(clienteData);
    }
}
