package com.instituto.gimnasio.domain.service.clase;

import com.instituto.gimnasio.domain.model.clase.ClaseDetalle;

import java.util.List;

public interface ClaseDetalleService {
    List<ClaseDetalle> findByClaseId(String uidClase);
    List<ClaseDetalle> findByClienteId(String uidCliente);
    ClaseDetalle save(ClaseDetalle ClaseDetalle);
}
