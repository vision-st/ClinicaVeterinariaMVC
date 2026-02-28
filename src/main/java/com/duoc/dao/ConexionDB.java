package com.duoc.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/veterinaria_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "usuario_dev_2";
    private static final String PASS = "usuario_dev_2";

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

}
