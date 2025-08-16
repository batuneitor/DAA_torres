package com.idat.cliente.infraestructure.adapters.cliente;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cliente")
public class ClienteData {
    public ClienteData() {
    }

    public ClienteData(String uid, String dni, String email, String apellidos, String nombres, String telefono, int activo) {
        this.uid = uid;
        this.dni = dni;
        this.email = email;
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.telefono = telefono;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getActivo() {
        return activo;
    }

    public void setActivo(int activo) {
        this.activo = activo;
    }

    @Id
    @Column(length = 40)
    private String uid;

    @Column(name = "dni", length = 30)
    private String dni;

    @Column(name = "email", length = 60)
    private String email;

    @Column(name = "apellidos", length = 60)
    private String apellidos;

    @Column(name = "nombres", length = 30)
    private String nombres;

    @Column(name = "telefono", length = 60)
    private String telefono;

    @Column(name = "activo")
    private int activo;
}
