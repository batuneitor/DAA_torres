package com.instituto.gimnasio.domain.model.cliente;

public interface ClienteRepository {
    Cliente findById(String uid);
}
