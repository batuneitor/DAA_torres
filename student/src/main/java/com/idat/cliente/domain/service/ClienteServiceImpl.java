package com.idat.cliente.domain.service;

import com.idat.cliente.domain.model.Cliente;
import com.idat.cliente.domain.model.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<Cliente> findAll() { return clienteRepository.findAll(); }

    @Override
    public Cliente findById(String uid) {
        return clienteRepository.findById(uid);
    }

    @Override
    public Cliente save(Cliente cliente) { return clienteRepository.save(cliente); }

    @Override
    public Cliente update(String uid, Cliente cliente) {
        return clienteRepository.update(uid, cliente);
    }

    @Override
    public void delete(String uid) {
        clienteRepository.delete(uid);
    }

}
