package com.duoc.dao;

import com.duoc.modelo.Mascota;

import java.util.List;

public interface MascotaDAO {
    boolean create(Mascota mascota);
    List<Mascota> readAll();
    boolean update(Mascota mascota);
    boolean delete(int id);
}
