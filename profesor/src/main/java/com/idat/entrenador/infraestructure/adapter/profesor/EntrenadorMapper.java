package com.idat.entrenador.infraestructure.adapter.profesor;

import com.idat.entrenador.domain.model.Entrenador;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface EntrenadorMapper {
    EntrenadorMapper MAPPER = Mappers.getMapper(EntrenadorMapper.class);

    Entrenador toModel(EntrenadorData entity);

    EntrenadorData toEntity(Entrenador domain);

}
