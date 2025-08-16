package com.instituto.gimnasio.infaestructure.adapters.clase;

import com.instituto.gimnasio.domain.model.clase.ClaseDetalle;
import org.mapstruct.factory.Mappers;


public interface ClaseDetalleMapper {
    ClaseDetalleMapper MAPPER = Mappers.getMapper(ClaseDetalleMapper.class);

    ClaseDetalle toModel(ClaseDetalleData entity);
    ClaseDetalleData toData(ClaseDetalle model);
}
