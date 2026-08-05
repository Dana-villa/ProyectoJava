/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tecnostore.model;

import java.time.LocalDateTime;

/**
 *
 * @author camper
 */
public class Credito {
    private int id;
    private int idCliente;
    private String nombreCliente;
    private double saldoPendiente;
    private LocalDateTime fechaUltimoAbono;
    
    public Credito(int id, int idCliente, String nombreCliente, double saldoPendiente, LocalDateTime fechaUltimoAbono) {
        this.id = id;
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.saldoPendiente = saldoPendiente;
        this.fechaUltimoAbono = fechaUltimoAbono;
    }
    
    public int getId(){return id;}
    public int getIdCliente(){return idCliente;} 
    public String getNombreCliente() { return nombreCliente; }
    public double getSaldoPendiente() { return saldoPendiente; }
    public void setSaldoPendiente(double saldoPendiente) { this.saldoPendiente = saldoPendiente; }
    public LocalDateTime getFechaUltimoAbono() { return fechaUltimoAbono; }
    public void setFechaUltimoAbono(LocalDateTime fechaUltimoAbono) { this.fechaUltimoAbono = fechaUltimoAbono; }

    @Override
    public String toString() {
        return String.format("%d. %s → $%,.0f", idCliente, nombreCliente, saldoPendiente);
    }
}
