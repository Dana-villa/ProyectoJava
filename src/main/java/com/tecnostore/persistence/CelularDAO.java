/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tecnostore.persistence;

import com.tecnostore.factory.FactoryCelular;
import com.tecnostore.model.Celular;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Dana
 */
public class CelularDAO {
    public void guardar(Celular c) throws SQLException {
        String sql = "INSERT INTO celulares (marca, modelo, sistema_operativo, gama, precio, stock) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getMarca());
            ps.setString(2, c.getModelo());
            ps.setString(3, c.getSistemaOperativo());
            ps.setString(4, c.getGama().name());
            ps.setDouble(5, c.getPrecio());
            ps.setInt(6, c.getStock());
            ps.executeUpdate();
            
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) c.setId(rs.getInt(1));
            }
        }
    }

    public List<Celular> obtenerTodos() throws SQLException {
        List<Celular> lista = new ArrayList<>();
        String sql = "SELECT * FROM celulares";
        try (Connection conn = ConexionDB.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(FactoryCelular.crearCelular(
                        rs.getInt("id"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getDouble("precio"),
                        rs.getInt("stock"),
                        rs.getString("sistema_operativo"),
                        rs.getString("gama")
                ));
            }
        }
        return lista;
    }

    public void actualizarStock(int id, int nuevoStock) throws SQLException {
        String sql = "UPDATE celulares SET stock = ? WHERE id = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nuevoStock);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }
}
