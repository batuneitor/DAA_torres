package com.instituto.gimnasio.infaestructure.adapters.clase;

import com.instituto.gimnasio.domain.model.clase.Clase;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ClaseMapper {
    ClaseMapper MAPPER = Mappers.getMapper(ClaseMapper.class);

    Clase toModel(ClaseData entity);

    ClaseData toData(Clase model);
}
