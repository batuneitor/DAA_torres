package com.instituto.gimnasio.domain.service.clase;

import com.instituto.gimnasio.domain.model.clase.Clase;

import java.util.List;

public interface ClaseService {
    List<Clase> findAll();
    Clase findById(String uid);
    Clase save(Clase clase);
}
