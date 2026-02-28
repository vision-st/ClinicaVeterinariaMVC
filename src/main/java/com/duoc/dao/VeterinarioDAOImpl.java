package com.duoc.dao;

import com.duoc.modelo.Mascota;
import com.duoc.modelo.Veterinario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VeterinarioDAOImpl implements VeterinarioDAO{
    @Override
    public boolean create(Veterinario veterinario) {
        String sql = "INSERT INTO veterinarios (nombre, especialidad) VALUES (?,?)";
        //try-catch-with-resources
        try(Connection conexion = ConexionDB.getConexion();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql)){
            preparedStatement.setString(1, veterinario.getNombre());
            preparedStatement.setString(2, veterinario.getEspecialidad());
            return preparedStatement.executeUpdate() > 0;
        }catch (SQLException ex){
            System.err.println("Error al registrar veterinario " + ex.getStackTrace());
        }
        return false;
    }

    @Override
    public List<Veterinario> readAll() {
        List<Veterinario> lista = new ArrayList<>();
        String sql = "SELECT * FROM veterinarios";

        try(Connection conexion = ConexionDB.getConexion();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql)){
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                lista.add(new Veterinario(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getString("especialidad")
                ));
            }
        }catch (SQLException ex){
            System.err.println("Error al registrar mascota " + ex.getStackTrace());
        }
        return lista;
    }

    @Override
    public boolean update(Veterinario veterinario) {
        String sql = "UPDATE veterinarios SET nombre = ?, especialidad = ? WHERE id = ?";
        //try-catch-with-resources
        try(Connection conexion = ConexionDB.getConexion();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql)){
            preparedStatement.setString(1, veterinario.getNombre());
            preparedStatement.setString(2, veterinario.getEspecialidad());
            preparedStatement.setInt(3, veterinario.getId());
            return preparedStatement.executeUpdate() > 0;
        }catch (SQLException ex){
            System.err.println("Error al registrar veterinario " + ex.getStackTrace());
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM veterinarios WHERE id = ?";
        //try-catch-with-resources
        try(Connection conexion = ConexionDB.getConexion();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            return preparedStatement.executeUpdate() > 0;
        }catch (SQLException ex){
            System.err.println("Error al registrar veterinario " + ex.getStackTrace());
        }
        return false;
    }
}
