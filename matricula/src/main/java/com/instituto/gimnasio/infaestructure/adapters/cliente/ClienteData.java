package com.instituto.gimnasio.infaestructure.adapters.cliente;

public class ClienteData {
    private String uid;
    private String dni;
    private String email;
    private String apellidos;
    private String nombres;
    private String telefono;
    private int activo;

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
}
