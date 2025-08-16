package com.idat.entrenador.infraestructure.adapter.profesor;

import com.idat.entrenador.domain.model.Entrenador;
import com.idat.entrenador.domain.model.EntrenadorRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class EntrenadorAdapter implements EntrenadorRepository {

    private final EntrenadorDataRepository entrenadorDataRepository;

    public EntrenadorAdapter(EntrenadorDataRepository entrenadorDataRepository) {
        this.entrenadorDataRepository = entrenadorDataRepository;
    }

    @Override
    public List<Entrenador> getEntrenadores() {
        return entrenadorDataRepository.findAll()
                .stream()
                .filter(entrenadorData -> entrenadorData.getActivo() == 1)
                .map(EntrenadorMapper.MAPPER::toModel)
                .toList();
    }

    @Override
    public Entrenador findById(String id) {
        Optional<EntrenadorData> entrenadorOptional = entrenadorDataRepository.findById(id);
        if(entrenadorOptional.isPresent()) {
            if(entrenadorOptional.get().getActivo() == 1) {
                return EntrenadorMapper.MAPPER.toModel(entrenadorOptional.get());
            }
        }

        return null;
    }

    @Override
    public Entrenador save(Entrenador entrenador) {
        EntrenadorData entrenadorData = entrenadorDataRepository.save(EntrenadorMapper.MAPPER.toEntity(entrenador));
        return EntrenadorMapper.MAPPER.toModel(entrenadorData);
    }

    @Override
    public Entrenador update(String uid, Entrenador entrenador) {
        Optional<EntrenadorData> entrenadorData = entrenadorDataRepository.findById(uid);
        if (entrenadorData.isPresent()) {
            EntrenadorData entrenadorPresent = EntrenadorMapper.MAPPER.toEntity(entrenador);
            return EntrenadorMapper.MAPPER.toModel(entrenadorDataRepository.save(entrenadorPresent));
        }

        return null;
    }

    @Override
    public void delete(String uid) {
        Optional<EntrenadorData> entrenador = entrenadorDataRepository.findById(uid);
        if (entrenador.isPresent()) {
            EntrenadorData entrenadorData = entrenador.get();
            entrenadorData.setActivo(0);
            entrenadorDataRepository.save(entrenadorData);
        }
    }
}
