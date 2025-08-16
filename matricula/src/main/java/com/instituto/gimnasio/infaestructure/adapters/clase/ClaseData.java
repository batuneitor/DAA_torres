package com.instituto.gimnasio.infaestructure.adapters.clase;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "clase")
public class ClaseData {
    @Id
    @Column(length = 40)
    private String uid;

    @Column(name = "uid_rutina", length = 40)
    private String uidRutina;

    @Column(name = "uid_entrenador", length = 40)
    private String uidEntrenador;

    public ClaseData() {
    }

    public ClaseData(String uid, String uidRutina, String uidEntrenador) {
        this.uid = uid;
        this.uidRutina = uidRutina;
        this.uidEntrenador = uidEntrenador;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getUidRutina() {
        return uidRutina;
    }

    public void setUidRutina(String uidRutina) {
        this.uidRutina = uidRutina;
    }

    public String getUidEntrenador() {
        return uidEntrenador;
    }

    public void setUidEntrenador(String uidEntrenador) {
        this.uidEntrenador = uidEntrenador;
    }
}
