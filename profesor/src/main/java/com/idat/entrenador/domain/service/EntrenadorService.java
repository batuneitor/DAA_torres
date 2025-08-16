package com.idat.entrenador.domain.service;

import com.idat.entrenador.domain.model.Entrenador;

import java.util.List;

public interface EntrenadorService {
    List<Entrenador> findAll();
    Entrenador findById(String id);
    Entrenador save(Entrenador entrenador);
    Entrenador update(String uid, Entrenador entrenador);
    void delete(String id);
}
