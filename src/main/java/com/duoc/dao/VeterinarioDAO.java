package com.duoc.dao;

import com.duoc.modelo.Veterinario;

import java.util.List;

public interface VeterinarioDAO {
    boolean create(Veterinario veterinario);
    List<Veterinario> readAll();
    boolean update(Veterinario veterinario);
    boolean delete(int id);
}
