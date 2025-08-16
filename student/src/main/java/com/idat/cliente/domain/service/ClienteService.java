package com.idat.cliente.domain.service;

import com.idat.cliente.domain.model.Cliente;

import java.util.List;

public interface ClienteService {
    List<Cliente> findAll();
    Cliente findById(String uid);
    Cliente save(Cliente cliente);
    Cliente update(String uid, Cliente cliente);
    void delete(String uid);
}
