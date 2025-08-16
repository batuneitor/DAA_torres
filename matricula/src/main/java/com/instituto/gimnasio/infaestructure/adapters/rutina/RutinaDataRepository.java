package com.instituto.gimnasio.infaestructure.adapters.rutina;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RutinaDataRepository extends JpaRepository<RutinaData, String> {
}
