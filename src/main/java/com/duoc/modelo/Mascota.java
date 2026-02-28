package com.duoc.modelo;

import com.duoc.enumeraciones.EstadoMascota;

public class Mascota {
    private int id;
    private String nombre;
    private String especie;
    private EstadoMascota estado;

    public Mascota(int id, String nombre, String especie, EstadoMascota estado) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public EstadoMascota getEstado() {
        return estado;
    }

    public void setEstado(EstadoMascota estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return id + " - " + nombre + "(" + especie + ")" ;
    }
}
