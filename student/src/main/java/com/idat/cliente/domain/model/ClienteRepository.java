package com.idat.cliente.domain.model;

import java.util.List;

public interface ClienteRepository {
    List<Cliente> findAll();

    Cliente findById(String uid);

    Cliente save(Cliente cliente);

    Cliente update(String uid, Cliente cliente);

    void delete(String uid);
}
