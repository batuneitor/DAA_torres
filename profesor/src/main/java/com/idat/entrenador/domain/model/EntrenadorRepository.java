package com.idat.entrenador.domain.model;

import java.util.List;

public interface EntrenadorRepository {
    List<Entrenador> getEntrenadores();
    Entrenador findById(String id);
    Entrenador save(Entrenador entrenador);
    Entrenador update(String uid, Entrenador entrenador);
    void delete(String uid);
}
