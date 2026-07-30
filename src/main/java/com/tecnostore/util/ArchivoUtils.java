/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tecnostore.util;

import com.tecnostore.model.Venta;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
/**
 *
 * @author Dana
 */
public class ArchivoUtils {
    public static void generarReporteVentas(List<Venta> ventas) {
        // Uso obligatorio de try-with-resources para gestión automática del archivo
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("reporte_ventas.txt"))) {
            writer.write("==========================================\n");
            writer.write("      TECNOSTORE - REPORTE DE VENTAS     \n");
            writer.write("==========================================\n\n");

            for (Venta v : ventas) {
                writer.write(String.format("Venta ID: %d | Cliente: %s | Fecha: %s | Total (+IVA): $%.2f\n",
                        v.getId(), v.getCliente().getNombre(), v.getFecha().toString(), v.getTotal()));
                writer.write("------------------------------------------\n");
            }
            System.out.println(">> Reporte generado exitosamente en 'reporte_ventas.txt'");
        } catch (IOException e) {
            System.err.println("Error al escribir el archivo: " + e.getMessage());
        }
    }
}
