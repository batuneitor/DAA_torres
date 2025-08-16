package com.instituto.gimnasio.infaestructure.adapters.clase;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClaseDataRepository extends JpaRepository<ClaseData, String> {
}
