package com.choucair.models;

public class  RegistroDatos {

    private String nombre;

    private String apellido;

    private String correo;

    private String compania;

    private String contrasena;

    // Constructor
    public RegistroDatos(String nombre, String apellido, String correo , String compania, String contrasena) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.compania = compania;
        this.contrasena = contrasena;
    }
    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public String getCompania() {
        return compania;
    }

    public String getContrasena() {
        return contrasena;
    }


}
