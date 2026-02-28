package com.duoc.dao;

import com.duoc.modelo.Cita;
import com.duoc.modelo.Mascota;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CitaDAOImpl implements CitaDAO{
    @Override
    public boolean create(Cita cita) {
        String sql = "INSERT INTO citas (id_mascota, id_veterinario, fecha, hora) VALUES (?,?,?,?)";
        //try-catch-with-resources
        try(Connection conexion = ConexionDB.getConexion();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql)){
            preparedStatement.setInt(1, cita.getIdMascota());
            preparedStatement.setInt(2, cita.getIdVeterinario());
            preparedStatement.setDate(3, cita.getFecha());
            preparedStatement.setTime(4, cita.getHora());
            return preparedStatement.executeUpdate() > 0;

        }catch (SQLException ex){
            System.err.println("Error al registrar cita " + ex.getStackTrace());
        }
        return false;
    }

    @Override
    public List<Cita> readAll() {
        List<Cita> lista = new ArrayList<>();
        String sql = "SELECT c.id, c.id_mascota, c.id_veterinario, c.fecha, c.hora, "+
                     "m.nombre AS mascota_nombre, v.nombre AS veterinario_nombre "+
                     "FROM citas c "+
                     "INNER JOIN mascotas m ON c.id_mascota = m.id "+
                     "INNER JOIN veterinarios v ON c.id_veterinario = v.id ";

        try(Connection conexion = ConexionDB.getConexion();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql)){
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                lista.add(new Cita(
                        resultSet.getInt("id"),
                        resultSet.getInt("id_mascota"),
                        resultSet.getInt("id_veterinario"),
                        resultSet.getDate("fecha"),
                        resultSet.getTime("hora"),
                        resultSet.getString("mascota_nombre"),
                        resultSet.getString("veterinario_nombre")));
            }
        }catch (SQLException ex){
            System.err.println("Error al registrar mascota " + ex.getStackTrace());
        }
        return lista;
    }

    @Override
    public boolean update(Cita cita) {
        String sql = "UPDATE citas SET id_mascota = ?, id_veterinario = ?, fecha = ?, hora = ? WHERE id = ?";
        //try-catch-with-resources
        try(Connection conexion = ConexionDB.getConexion();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql)){
            preparedStatement.setInt(1, cita.getIdMascota());
            preparedStatement.setInt(2, cita.getIdVeterinario());
            preparedStatement.setDate(3, cita.getFecha());
            preparedStatement.setTime(4, cita.getHora());
            preparedStatement.setInt(5, cita.getId());
            return preparedStatement.executeUpdate() > 0;
        }catch (SQLException ex){
            System.err.println("Error al registrar mascota " + ex.getStackTrace());
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM citas WHERE id = ?";
        //try-catch-with-resources
        try(Connection conexion = ConexionDB.getConexion();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql)){
            preparedStatement.setInt(1,id);
            return preparedStatement.executeUpdate() > 0;
        }catch (SQLException ex){
            System.err.println("Error al borrar cita " + ex.getStackTrace());
        }
        return false;
    }
}
