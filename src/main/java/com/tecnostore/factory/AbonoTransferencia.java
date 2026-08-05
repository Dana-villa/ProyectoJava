/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tecnostore.factory;

/**
 *
 * @author camper
 */
public class AbonoTransferencia implements EstrategiaAbono{
    @Override
    public double aplicarAbono(double saldoActual, double montoAbono){
    return saldoActual - montoAbono;
}
    @Override
    public String getTipoMetodo(){
        return "Transferencia Bancaria";
    }
}
