package com.instituto.gimnasio.infaestructure.adapters.rutina;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "rutina")
public class RutinaData {
    @Id
    @Column(length = 40)
    private String uid;

    @Column(name = "nombre", length = 60)
    private String nombre;

    @Column(name = "nivel", length = 5)
    private String nivel;

    @Column(name = "categoria", length = 60)
    private String categoria;

    public RutinaData() {
    }

    public RutinaData(String uid, String nombre, String nivel, String categoria) {
        this.uid = uid;
        this.nombre = nombre;
        this.nivel = nivel;
        this.categoria = categoria;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
