package com.instituto.gimnasio.domain.service.rutina;

import com.instituto.gimnasio.domain.model.rutina.Rutina;
import com.instituto.gimnasio.domain.model.rutina.RutinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RutinaServiceImpl implements RutinaService {

    private final RutinaRepository rutinaRepository;

    public RutinaServiceImpl(RutinaRepository rutinaRepository) {
        this.rutinaRepository = rutinaRepository;
    }

    @Override
    public List<Rutina> findAll() {
        return rutinaRepository.findAll();
    }

    @Override
    public Rutina findById(String id) {
        return rutinaRepository.findById(id);
    }

    @Override
    public Rutina save(Rutina rutina) {
        return rutinaRepository.save(rutina);
    }
}
