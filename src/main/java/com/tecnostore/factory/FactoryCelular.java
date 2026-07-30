/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tecnostore.factory;

import com.tecnostore.model.CategoriaGama;
import com.tecnostore.model.Celular;
/**
 *
 * @author Dana
 */
public class FactoryCelular {
    public static Celular crearCelular(int id, String marca, String modelo, double precio, int stock, String so, String gamaStr) {
        CategoriaGama gama = CategoriaGama.valueOf(gamaStr.toUpperCase());
        return new Celular(id, marca, modelo, precio, stock, so, gama);
    }
}
