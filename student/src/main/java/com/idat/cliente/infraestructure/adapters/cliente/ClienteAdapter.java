package com.idat.cliente.infraestructure.adapters.cliente;

import com.idat.cliente.domain.model.Cliente;
import com.idat.cliente.domain.model.ClienteRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ClienteAdapter implements ClienteRepository {

    private final ClienteDataRepository clienteDataRepository;

    public ClienteAdapter(ClienteDataRepository clienteDataRepository) {
        this.clienteDataRepository = clienteDataRepository;
    }

    @Override
    public List<Cliente> findAll() {
        return clienteDataRepository.findAll()
                .stream()
                .filter(clienteData -> clienteData.getActivo() != 0)
                .map(ClienteMapper.MAPPER::toDomain)
                .toList();
    }

    @Override
    public Cliente findById(String uid) {
        Cliente cliente = null;

        Optional<ClienteData> clienteData = clienteDataRepository.findById(uid);
        if (clienteData.isPresent()) {
            ClienteData sd = clienteData.get();
            if (sd.getActivo() == 1) {
                return ClienteMapper.MAPPER.toDomain(clienteData.get());
            }
        }

        return cliente;
    }

    @Override
    public Cliente save(Cliente cliente) {
        ClienteData clienteData = clienteDataRepository.save(ClienteMapper.MAPPER.toEntity(cliente));
        return ClienteMapper.MAPPER.toDomain(clienteData);
    }

    @Override
    public Cliente update(String uid, Cliente cliente) {
        Optional<ClienteData> clienteData = clienteDataRepository.findById(uid);
        if (clienteData.isPresent()) {
            ClienteData clienteData2 = ClienteMapper.MAPPER.toEntity(cliente);
            return ClienteMapper.MAPPER.toDomain(clienteDataRepository.save(clienteData2));
        }

        return null;
    }

    @Override
    public void delete(String uid) {
        Optional<ClienteData> cliente = clienteDataRepository.findById(uid);
        if (cliente.isPresent()) {
            ClienteData clienteData = cliente.get();
            clienteData.setActivo(0);
            clienteDataRepository.save(clienteData);
        }
    }

}
