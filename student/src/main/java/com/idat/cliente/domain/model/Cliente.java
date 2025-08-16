package com.idat.cliente.domain.model;

public record Cliente(
        String uid,
        String dni,
        String email,
        String apellidos,
        String nombres,
        String telefono,
        int activo
) {
}
