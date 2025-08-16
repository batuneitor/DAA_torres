package com.instituto.gimnasio.domain.service.clase;

import com.instituto.gimnasio.domain.model.clase.Clase;
import com.instituto.gimnasio.domain.model.clase.ClaseRepository;
import com.instituto.gimnasio.domain.model.rutina.Rutina;
import com.instituto.gimnasio.domain.model.rutina.RutinaRepository;
import com.instituto.gimnasio.domain.model.entrenador.Entrenador;
import com.instituto.gimnasio.domain.model.entrenador.EntrenadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClaseServiceImpl implements ClaseService {

    private final ClaseRepository claseRepository;
    private final RutinaRepository rutinaRepository;
    private final EntrenadorRepository entrenadorRepository;

    public ClaseServiceImpl(ClaseRepository claseRepository, RutinaRepository rutinaRepository, EntrenadorRepository entrenadorRepository) {
        this.claseRepository = claseRepository;
        this.rutinaRepository = rutinaRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    @Override
    public List<Clase> findAll() {
        return claseRepository.findAll();
    }

    @Override
    public Clase findById(String uid) {
        return claseRepository.findById(uid);
    }

    @Override
    public Clase save(Clase clase) {
        Rutina rutina = rutinaRepository.findById(clase.uidRutina());
        Entrenador entrenador = entrenadorRepository.findById(clase.uidEntrenador());
        if(rutina != null && entrenador != null){
            return claseRepository.save(clase);
        }
        return null;
    }
}
