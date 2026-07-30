/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tecnostore.service;

import com.tecnostore.model.*;
import com.tecnostore.persistence.*;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;
/**
 *
 * @author Dana
 */
public class GestorTecnoStore {
    private final CelularDAO celularDAO = new CelularDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final VentaDAO ventaDAO = new VentaDAO();
    
    private final List<Venta> memoriaVentas = new ArrayList<>();

    // --- REPORTES CON STREAM API ---
    public List<Celular> obtenerStockBajo() throws SQLException {
        return celularDAO.obtenerTodos().stream()
                .filter(c -> c.getStock() < 5)
                .collect(Collectors.toList());
    }

    public Map<Integer, Integer> obtenerTop3Vendidos() {
        return memoriaVentas.stream()
                .flatMap(v -> v.getItems().stream())
                .collect(Collectors.groupingBy(item -> item.getCelular().getId(),
                        Collectors.summingInt(ItemVenta::getCantidad)))
                .entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(3)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public List<Venta> getMemoriaVentas() { return memoriaVentas; }
    public CelularDAO getCelularDAO() { return celularDAO; }
    public ClienteDAO getClienteDAO() { return clienteDAO; }
    public VentaDAO getVentaDAO() { return ventaDAO; }
}
