package com.instituto.gimnasio.infaestructure.adapters.clase;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "clase_detalle")
public class ClaseDetalleData {

    @Id
    @GeneratedValue
    private Long uid;

    @Column(name = "uid_clase", length = 40)
    private String uidClase;

    @Column(name = "uid_cliente", length = 40)
    private String uidCliente;
}
