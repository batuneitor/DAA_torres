package com.idat.entrenador.domain.service;

import com.idat.entrenador.domain.model.Entrenador;
import com.idat.entrenador.domain.model.EntrenadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntrenadorServiceImpl implements EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;

    public EntrenadorServiceImpl(EntrenadorRepository entrenadorRepository) {
        this.entrenadorRepository = entrenadorRepository;
    }

    @Override
    public List<Entrenador> findAll() { return entrenadorRepository.getEntrenadores(); }

    @Override
    public Entrenador findById(String id) {
        return entrenadorRepository.findById(id);
    }

    @Override
    public Entrenador save(Entrenador entrenador) {
        return entrenadorRepository.save(entrenador);
    }

    @Override
    public Entrenador update(String uid, Entrenador entrenador) {
        return entrenadorRepository.update(uid, entrenador);
    }

    @Override
    public void delete(String id) {
        entrenadorRepository.delete(id);
    }
}
