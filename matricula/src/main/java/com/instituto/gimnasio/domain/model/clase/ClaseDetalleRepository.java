package com.instituto.gimnasio.domain.model.clase;

import java.util.List;

public interface ClaseDetalleRepository {
    List<ClaseDetalle> findByClaseId(String uidClase);
    List<ClaseDetalle> findByClienteId(String uidCliente);
    ClaseDetalle save(ClaseDetalle claseDetalle);
}
