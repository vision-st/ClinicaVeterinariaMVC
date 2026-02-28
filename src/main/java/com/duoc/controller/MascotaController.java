package com.duoc.controller;

import com.duoc.dao.MascotaDAO;
import com.duoc.dao.MascotaDAOImpl;
import com.duoc.enumeraciones.EstadoMascota;
import com.duoc.modelo.Mascota;

import javax.swing.*;

public class MascotaController {

    private MascotaDAO dao;

    public MascotaController() {
        this.dao = new MascotaDAOImpl();
    }

    public boolean regustrarMascota(String nombre, String especie, Object estadoObj){
        if(nombre == null || nombre.trim().isEmpty()){
            JOptionPane.showMessageDialog(null, "El nombre no puede estar vacio");
            return false;
        }

        try{
            EstadoMascota estado = (estadoObj instanceof EstadoMascota) ? (EstadoMascota) estadoObj : EstadoMascota.valueOf(estadoObj.toString());

            Mascota nuevaMascota = new Mascota(8, nombre, especie, estado);

            boolean exito = dao.create(nuevaMascota);

            if(exito){
                JOptionPane.showMessageDialog(null, "Exito");
            }
            return exito;
        }catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(null, "Fallo");
            return false;
        }

    }




}
