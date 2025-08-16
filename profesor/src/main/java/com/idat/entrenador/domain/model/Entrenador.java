package com.idat.entrenador.domain.model;

public record Entrenador(
        String uid,
        String dni,
        String nombres,
        String apellidos,
        String telefono,
        String email,
        int activo
) {
}

