package com.ejemplo.appmascotas;

public class Mascota {

    public String nombre;
    public String tipo;
    public int edad;
    public String duenio;

    public Mascota() {
    }

    public Mascota(String nombre, String tipo, int edad, String duenio) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.edad = edad;
        this.duenio = duenio;
    }
}