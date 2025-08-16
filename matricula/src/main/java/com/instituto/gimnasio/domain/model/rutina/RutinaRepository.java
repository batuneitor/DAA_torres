package com.instituto.gimnasio.domain.model.rutina;

import java.util.List;

public interface RutinaRepository {
    List<Rutina> findAll();
    Rutina findById(String id);
    Rutina save(Rutina rutina);
}
