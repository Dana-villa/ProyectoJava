/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tecnostore.persistence;


import com.tecnostore.model.Credito;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author camper
 */
public class CreditoDAO {

      public List<Credito> obtenerTodosConClientes() throws SQLException {
        List<Credito> lista = new ArrayList<>();
        String sql = "SELECT cr.id, cr.id_cliente, cl.nombre, cr.saldo_pendiente, cr.fecha_ultimo_abono " +
                     "FROM creditos cr " +
                     "INNER JOIN clientes cl ON cr.id_cliente = cl.id";

        try (Connection conn = ConexionDB.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Timestamp ts = rs.getTimestamp("fecha_ultimo_abono");
                LocalDateTime fecha = (ts != null) ? ts.toLocalDateTime() : LocalDateTime.now();

                lista.add(new Credito(
                        rs.getInt("id"),
                        rs.getInt("id_cliente"),
                        rs.getString("nombre"),
                        rs.getDouble("saldo_pendiente"),
                        fecha
                ));
            }
        }
        return lista;
    }

    
    public void actualizarSaldo(int idCliente, double nuevoSaldo) throws SQLException {
        String sql = "UPDATE creditos SET saldo_pendiente = ?, fecha_ultimo_abono = ? WHERE id_cliente = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, nuevoSaldo);
            ps.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            ps.setInt(3, idCliente);
            ps.executeUpdate();
        }
    }
}
