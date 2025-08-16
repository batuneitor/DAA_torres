package com.instituto.gimnasio.infaestructure.adapters.cliente;

import com.instituto.gimnasio.domain.model.cliente.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ClienteMapper {
    ClienteMapper MAPPER = Mappers.getMapper(ClienteMapper.class);

    Cliente toDomain(ClienteData entity);

    ClienteData toEntity(Cliente domain);
}
