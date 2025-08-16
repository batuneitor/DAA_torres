package com.instituto.gimnasio.domain.service.rutina;

import com.instituto.gimnasio.domain.model.rutina.Rutina;

import java.util.List;

public interface RutinaService {
    List<Rutina> findAll();
    Rutina findById(String id);
    Rutina save(Rutina rutina);
}
