package com.instituto.gimnasio.infaestructure.adapters.clase;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClaseDetalleDataRepository extends JpaRepository<ClaseDetalleData, Long> {
    List<ClaseDetalleData> findByUidClase(String uidClase);
    List<ClaseDetalleData> findByUidCliente(String uidCliente);

}
