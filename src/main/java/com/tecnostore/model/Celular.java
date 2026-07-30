/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tecnostore.model;

/**
 *
 * @author Dana
 */
public class Celular {
    private int id;
    private final String marca;
    private final String modelo;
    private double precio;
    private int stock;
    private final String sistemaOperativo;
    private final CategoriaGama gama;

    public Celular(int id, String marca, String modelo, double precio, int stock, String sistemaOperativo, CategoriaGama gama) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.stock = stock;
        this.sistemaOperativo = sistemaOperativo;
        this.gama = gama;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public String getSistemaOperativo() { return sistemaOperativo; }
    public CategoriaGama getGama() { return gama; }

    @Override
    public String toString() {
        return String.format("ID: %d | %s %s | OS: %s | Gama: %s | Precio: $%.2f | Stock: %d", 
                id, marca, modelo, sistemaOperativo, gama, precio, stock);
    }
}
