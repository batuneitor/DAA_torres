package com.instituto.gimnasio.domain.model.cliente;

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
