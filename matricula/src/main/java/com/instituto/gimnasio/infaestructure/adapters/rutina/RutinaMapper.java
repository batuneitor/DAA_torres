package com.instituto.gimnasio.infaestructure.adapters.rutina;

import com.instituto.gimnasio.domain.model.rutina.Rutina;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface RutinaMapper {
    RutinaMapper MAPPER = Mappers.getMapper(RutinaMapper.class);

    Rutina toModel(RutinaData entity);

    RutinaData toData(Rutina model);
}
