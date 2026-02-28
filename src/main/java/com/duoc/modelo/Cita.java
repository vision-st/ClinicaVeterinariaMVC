package com.duoc.modelo;

import java.sql.Date;
import java.sql.Time;

public class Cita {

    private int id;
    private int idMascota;
    private int idVeterinario;
    private Date fecha;
    private Time hora;

    private String nombreMascota;
    private String nombreVeterinario;

    public Cita(int idMascota, int idVeterinario, Date fecha, Time hora){
        this.idMascota = idMascota;
        this.idVeterinario = idVeterinario;
        this.fecha = fecha;
        this.hora = hora;
    }

    public Cita(int id, int idMascota, int idVeterinario, Date fecha, Time hora, String nombreMascota, String nombreVeterinario ){
        this.id = id;
        this.idMascota = idMascota;
        this.idVeterinario = idVeterinario;
        this.fecha = fecha;
        this.hora = hora;
        this.nombreMascota = nombreMascota;
        this.nombreVeterinario = nombreVeterinario;
    }

    public int getId() {
        return id;
    }

    public int getIdMascota() {
        return idMascota;
    }

    public int getIdVeterinario() {
        return idVeterinario;
    }

    public Date getFecha() {
        return fecha;
    }

    public Time getHora() {
        return hora;
    }

    public String getNombreMascota() {
        return nombreMascota;
    }

    public String getNombreVeterinario() {
        return nombreVeterinario;
    }
}
