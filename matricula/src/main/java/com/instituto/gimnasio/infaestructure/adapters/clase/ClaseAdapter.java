package com.instituto.gimnasio.infaestructure.adapters.clase;

import com.instituto.gimnasio.domain.model.clase.Clase;
import com.instituto.gimnasio.domain.model.clase.ClaseRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ClaseAdapter implements ClaseRepository {
    private final ClaseDataRepository claseDataRepository;

    public ClaseAdapter(ClaseDataRepository claseDataRepository) {
        this.claseDataRepository = claseDataRepository;
    }

    @Override
    public List<Clase> findAll() {
        return claseDataRepository
                .findAll()
                .stream()
                .map(ClaseMapper.MAPPER::toModel)
                .toList();
    }

    @Override
    public Clase findById(String uid) {
        Optional<ClaseData> optional = claseDataRepository.findById(uid);
        return optional.map(ClaseMapper.MAPPER::toModel).orElse(null);
    }

    @Override
    public Clase findByEntrenadorAndRutina(String uidEntrenador, String uidRutina) {
        return null;
    }

    @Override
    public Clase save(Clase clase) {
        ClaseData data = ClaseMapper.MAPPER.toData(clase);
        return ClaseMapper.MAPPER.toModel(claseDataRepository.save(data));
    }
}
