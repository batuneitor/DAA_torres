package com.instituto.gimnasio.infaestructure.adapters.entrenador;

import com.instituto.gimnasio.domain.model.entrenador.Entrenador;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface EntrenadorMapper {
    EntrenadorMapper MAPPER = Mappers.getMapper(EntrenadorMapper.class);

    Entrenador toModel(EntrenadorData entity);

    EntrenadorData toEntity(Entrenador domain);
}
