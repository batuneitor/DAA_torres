package com.idat.entrenador.infraestructure.adapter.profesor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntrenadorDataRepository extends JpaRepository<EntrenadorData, String> {
}
