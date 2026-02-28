package com.duoc.dao;

import com.duoc.modelo.Cita;

import java.util.List;

public interface CitaDAO {
    boolean create(Cita cita);
    List<Cita> readAll();
    boolean update(Cita cita);
    boolean delete(int id);
}
