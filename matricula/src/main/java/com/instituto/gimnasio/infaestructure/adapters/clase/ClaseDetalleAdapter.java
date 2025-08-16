package com.instituto.gimnasio.infaestructure.adapters.clase;

import com.instituto.gimnasio.domain.model.clase.ClaseDetalle;
import com.instituto.gimnasio.domain.model.clase.ClaseDetalleRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ClaseDetalleAdapter implements ClaseDetalleRepository {

    private final ClaseDetalleDataRepository claseDetalleDataRepository;

    public ClaseDetalleAdapter(ClaseDetalleDataRepository claseDetalleDataRepository) {
        this.claseDetalleDataRepository = claseDetalleDataRepository;
    }


    @Override
    public List<ClaseDetalle> findByClaseId(String uidClase) {
        return claseDetalleDataRepository.findByUidClase(uidClase)
                .stream()
                .map(ClaseDetalleMapper.MAPPER::toModel)
                .toList();
    }

    @Override
    public List<ClaseDetalle> findByClienteId(String uidCliente) {
        return claseDetalleDataRepository.findByUidCliente(uidCliente)
                .stream()
                .map(ClaseDetalleMapper.MAPPER::toModel)
                .toList();
    }

    @Override
    public ClaseDetalle save(ClaseDetalle claseDetalle) {
        ClaseDetalleData data  = ClaseDetalleMapper.MAPPER.toData(claseDetalle);
        return ClaseDetalleMapper.MAPPER
                .toModel(claseDetalleDataRepository.save(data));
    }
}
