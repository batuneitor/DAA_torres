package com.idat.entrenador.infraestructure.adapter.profesor;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "entrenador")
public class EntrenadorData {
    @Id
    @Column(length = 40)
    private String uid;

    @Column(name = "dni", length = 30)
    private String dni;

    @Column(name = "nombres", length = 60)
    private String nombres;

    @Column(name = "apellidos", length = 60)
    private String apellidos;

    @Column(name = "telefono", length = 30)
    private String telefono;

    @Column(name = "email", length = 60)
    private String email;

    @Column(name = "activo")
    private int activo;

    public EntrenadorData() {
    }

    public EntrenadorData(String uid, String dni, String nombres, String apellidos, String telefono, String email, int activo) {
        this.uid = uid;
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.email = email;
        this.activo = activo;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getActivo() {
        return activo;
    }

    public void setActivo(int activo) {
        this.activo = activo;
    }
}

