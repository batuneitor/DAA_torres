package com.idat.cliente.infraestructure.adapters.cliente;

import com.idat.cliente.domain.model.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ClienteMapper {
    ClienteMapper MAPPER = Mappers.getMapper(ClienteMapper.class);

    Cliente toDomain(ClienteData entity);

    ClienteData toEntity(Cliente domain);
}
