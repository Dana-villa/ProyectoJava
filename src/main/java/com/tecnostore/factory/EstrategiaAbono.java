/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tecnostore.factory;

/**
 *
 * @author camper
 */
public interface EstrategiaAbono {
    double aplicarAbono(double saldoActural, double montoAbono);
    String getTipoMetodo();
}
