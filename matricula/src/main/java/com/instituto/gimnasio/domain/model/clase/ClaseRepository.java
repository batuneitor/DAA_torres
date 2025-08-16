package com.instituto.gimnasio.domain.model.clase;

import java.util.List;

public interface ClaseRepository {
    List<Clase> findAll();
    Clase findById(String uid);
    Clase findByEntrenadorAndRutina(String uidEntrenador, String uidRutina);
    Clase save(Clase clase);
}
