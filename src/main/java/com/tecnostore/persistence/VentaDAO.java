/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tecnostore.persistence;

import com.tecnostore.model.ItemVenta;
import com.tecnostore.model.Venta;
import java.sql.*;
/**
 *
 * @author Dana
 */
public class VentaDAO {
    public void guardarVenta(Venta v) throws SQLException {
        String sqlVenta = "INSERT INTO ventas (id_cliente, fecha, total) VALUES (?, ?, ?)";
        String sqlDetalle = "INSERT INTO detalle_ventas (id_venta, id_celular, cantidad, subtotal) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionDB.getConnection()) {
            conn.setAutoCommit(false); // Transacción JDBC
            try (PreparedStatement psVenta = conn.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS)) {
                psVenta.setInt(1, v.getCliente().getId());
                psVenta.setTimestamp(2, Timestamp.valueOf(v.getFecha()));
                psVenta.setDouble(3, v.getTotal());
                psVenta.executeUpdate();

                ResultSet rs = psVenta.getGeneratedKeys();
                int idVenta = 0;
                if (rs.next()) idVenta = rs.getInt(1);

                try (PreparedStatement psDetalle = conn.prepareStatement(sqlDetalle)) {
                    for (ItemVenta item : v.getItems()) {
                        psDetalle.setInt(1, idVenta);
                        psDetalle.setInt(2, item.getCelular().getId());
                        psDetalle.setInt(3, item.getCantidad());
                        psDetalle.setDouble(4, item.getSubtotal());
                        psDetalle.addBatch();
                    }
                    psDetalle.executeBatch();
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }
}
