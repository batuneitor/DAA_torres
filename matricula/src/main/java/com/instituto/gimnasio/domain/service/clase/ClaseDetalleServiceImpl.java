package com.instituto.gimnasio.domain.service.clase;

import com.instituto.gimnasio.domain.model.clase.ClaseDetalle;
import com.instituto.gimnasio.domain.model.clase.ClaseDetalleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClaseDetalleServiceImpl implements ClaseDetalleService {

    private final ClaseDetalleRepository claseDetalleRepository;

    public ClaseDetalleServiceImpl(ClaseDetalleRepository claseDetalleRepository) {
        this.claseDetalleRepository = claseDetalleRepository;
    }

    @Override
    public List<ClaseDetalle> findByClaseId(String uidClase) {
        return claseDetalleRepository.findByClaseId(uidClase);
    }

    @Override
    public List<ClaseDetalle> findByClienteId(String uidCliente) {
        return claseDetalleRepository.findByClienteId(uidCliente);
    }

    @Override
    public ClaseDetalle save(ClaseDetalle claseDetalle) {
        return claseDetalleRepository.save(claseDetalle);
    }
}
