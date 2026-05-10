package org.espe.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RopaDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/instaclothes"; // Cambiado el puerto
    private static final String USER = "root"; // Asegúrate de que este usuario existe
    private static final String PASSWORD = ""; // Si tienes contraseña, cámbiala aquí

    public List<Ropa> listarRopa() {
        List<Ropa> listaRopa = new ArrayList<>();
        String query = "SELECT * FROM ropa";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Ropa ropa = new Ropa(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio")
                );
                listaRopa.add(ropa);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener la lista de ropa: " + e.getMessage());
        }
        return listaRopa;
    }
}
