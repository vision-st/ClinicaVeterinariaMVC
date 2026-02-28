package com.duoc.dao;

import com.duoc.enumeraciones.EstadoMascota;
import com.duoc.modelo.Mascota;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAOImpl implements MascotaDAO{

    @Override
    public boolean create(Mascota mascota) {
        String sql = "INSERT INTO mascotas (nombre, especie, estado) VALUES (?,?,?)";
        //try-catch-with-resources
        try(Connection conexion = ConexionDB.getConexion();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql)){
            preparedStatement.setString(1, mascota.getNombre());
            preparedStatement.setString(2, mascota.getEspecie());
            preparedStatement.setString(3, mascota.getEstado().name());
        return preparedStatement.executeUpdate() > 0;
        }catch (SQLException ex){
            System.err.println("Error al registrar mascota " + ex.getStackTrace());
        }
        return false;
    }

    @Override
    public List<Mascota> readAll() {
        List<Mascota> lista = new ArrayList<>();
        String sql = "SELECT * FROM mascotas";

        try(Connection conexion = ConexionDB.getConexion();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql)){
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                lista.add(new Mascota(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getString("especie"),
                        EstadoMascota.valueOf(resultSet.getString("estado"))
                        ));
            }
        }catch (SQLException ex){
            System.err.println("Error al registrar mascota " + ex.getStackTrace());
        }
        return lista;
    }

    @Override
    public boolean update(Mascota mascota) {
        String sql = "UPDATE mascotas SET nombre = ?, especie = ?, estado = ? WHERE id = ?";
        //try-catch-with-resources
        try(Connection conexion = ConexionDB.getConexion();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql)){
            preparedStatement.setString(1, mascota.getNombre());
            preparedStatement.setString(2, mascota.getEspecie());
            preparedStatement.setString(3, mascota.getEstado().toString());
            preparedStatement.setInt(4, mascota.getId());
            return preparedStatement.executeUpdate() > 0;
        }catch (SQLException ex){
            System.err.println("Error al registrar mascota " + ex.getStackTrace());
        }
        return false;
    }

    @Override
    public boolean delete(int id) {

        String sql = "DELETE FROM mascotas WHERE id = ?";
        //try-catch-with-resources
        try(Connection conexion = ConexionDB.getConexion();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql)){
            preparedStatement.setInt(1,id);
            return preparedStatement.executeUpdate() > 0;
        }catch (SQLException ex){
            System.err.println("Error al registrar mascota " + ex.getStackTrace());
        }
        return false;
    }
}
