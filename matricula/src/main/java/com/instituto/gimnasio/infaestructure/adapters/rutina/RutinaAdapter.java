package com.instituto.gimnasio.infaestructure.adapters.rutina;

import com.instituto.gimnasio.domain.model.rutina.Rutina;
import com.instituto.gimnasio.domain.model.rutina.RutinaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class RutinaAdapter implements RutinaRepository {
    private final RutinaDataRepository rutinaDataRepository;

    public RutinaAdapter(RutinaDataRepository rutinaDataRepository) {
        this.rutinaDataRepository = rutinaDataRepository;
    }

    @Override
    public List<Rutina> findAll() {
        return rutinaDataRepository.findAll()
                .stream()
                .map(RutinaMapper.MAPPER::toModel)
                .toList();
    }

    @Override
    public Rutina findById(String id) {
        Optional<RutinaData> rutinaOptional = rutinaDataRepository.findById(id);
        return rutinaOptional.map(RutinaMapper.MAPPER::toModel).orElse(null);
    }

    @Override
    public Rutina save(Rutina rutina) {
        RutinaData rutinaData = RutinaMapper.MAPPER.toData(rutina);
        return RutinaMapper.MAPPER.toModel(rutinaDataRepository.save(rutinaData));
    }
}
