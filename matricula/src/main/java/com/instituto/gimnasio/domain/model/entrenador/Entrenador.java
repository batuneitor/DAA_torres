package com.instituto.gimnasio.domain.model.entrenador;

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
