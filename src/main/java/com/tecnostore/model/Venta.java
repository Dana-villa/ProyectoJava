/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tecnostore.model;

import java.time.LocalDateTime;
import java.util.List;
/**
 *
 * @author Dana
 */
public class Venta {
    private final int id;
    private final Cliente cliente;
    private final List<ItemVenta> items;
    private final LocalDateTime fecha;
    private final double total;

    public Venta(int id, Cliente cliente, List<ItemVenta> items, LocalDateTime fecha) {
        this.id = id;
        this.cliente = cliente;
        this.items = items;
        this.fecha = fecha;
        this.total = calcularTotal();
    }

    private double calcularTotal() {
        double subtotal = items.stream().mapToDouble(ItemVenta::getSubtotal).sum();
        return subtotal * 1.19; // IVA del 19%
    }

    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public List<ItemVenta> getItems() { return items; }
    public LocalDateTime getFecha() { return fecha; }
    public double getTotal() { return total; }
}

