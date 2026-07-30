/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tecnostore.model;

/**
 *
 * @author Dana
 */
public class ItemVenta {
    private final Celular celular;
    private final int cantidad;
    private final double subtotal;

    public ItemVenta(Celular celular, int cantidad) {
        this.celular = celular;
        this.cantidad = cantidad;
        this.subtotal = celular.getPrecio() * cantidad;
    }

    public Celular getCelular() { return celular; }
    public int getCantidad() { return cantidad; }
    public double getSubtotal() { return subtotal; }
}

