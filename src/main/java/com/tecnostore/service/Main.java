/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tecnostore.service;

import com.tecnostore.factory.FactoryCelular;
import com.tecnostore.model.*;
import com.tecnostore.util.ArchivoUtils;
import com.tecnostore.util.Validador;

import java.time.LocalDateTime;
import java.util.*;
/**
 *
 * @author Dana
 */
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final GestorTecnoStore gestor = new GestorTecnoStore();

    public static void main(String[] args) {
        int opcion = 0;
        do {
            System.out.println("\n--- TECNOSTORE: SISTEMA DE VENTAS ---");
            System.out.println("1. Registrar Celular");
            System.out.println("2. Registrar Cliente");
            System.out.println("3. Registrar Venta");
            System.out.println("4. Mostrar Celulares con Stock Bajo (<5)");
            System.out.println("5. Generar Archivo Reporte de Ventas");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1 -> registrarCelular();
                    case 2 -> registrarCliente();
                    case 3 -> registrarVenta();
                    case 4 -> mostrarStockBajo();
                    case 5 -> ArchivoUtils.generarReporteVentas(gestor.getMemoriaVentas());
                    case 6 -> System.out.println("Saliendo del sistema...");
                    default -> System.out.println("Opción inválida.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 6);
    }

    private static void registrarCelular() throws Exception {
        System.out.print("Marca: "); String marca = sc.nextLine();
        System.out.print("Modelo: "); String modelo = sc.nextLine();
        System.out.print("SO: "); String so = sc.nextLine();
        System.out.print("Gama (ALTA, MEDIA, BAJA): "); String gama = sc.nextLine();
        System.out.print("Precio: "); double precio = Double.parseDouble(sc.nextLine());
        System.out.print("Stock: "); int stock = Integer.parseInt(sc.nextLine());

        if (!Validador.esPositivo(precio) || stock < 0) {
            throw new IllegalArgumentException("El precio y stock deben ser valores positivos.");
        }

        Celular c = FactoryCelular.crearCelular(0, marca, modelo, precio, stock, so, gama);
        gestor.getCelularDAO().guardar(c);
        System.out.println(">> Celular registrado con éxito.");
    }

    private static void registrarCliente() throws Exception {
        System.out.print("Nombre: "); String nombre = sc.nextLine();
        System.out.print("Identificación: "); String id = sc.nextLine();
        System.out.print("Correo: "); String correo = sc.nextLine();
        System.out.print("Teléfono: "); String tel = sc.nextLine();

        if (!Validador.esCorreoValido(correo)) {
            throw new IllegalArgumentException("El formato del correo es inválido.");
        }

        Cliente cl = new Cliente(0, nombre, id, correo, tel);
        gestor.getClienteDAO().guardar(cl);
        System.out.println(">> Cliente registrado correctamente.");
    }

    private static void registrarVenta() throws Exception {
        List<Cliente> clientes = gestor.getClienteDAO().obtenerTodos();
        List<Celular> celulares = gestor.getCelularDAO().obtenerTodos();

        if (clientes.isEmpty() || celulares.isEmpty()) {
            System.out.println("Se requieren clientes y celulares en la BD para vender.");
            return;
        }

        System.out.println("Seleccione Cliente ID:");
        clientes.forEach(System.out::println);
        int idCl = Integer.parseInt(sc.nextLine());
        Cliente clienteSel = clientes.stream().filter(c -> c.getId() == idCl).findFirst().orElseThrow();

        System.out.println("Seleccione Celular ID:");
        celulares.forEach(System.out::println);
        int idCel = Integer.parseInt(sc.nextLine());
        Celular celularSel = celulares.stream().filter(c -> c.getId() == idCel).findFirst().orElseThrow();

        System.out.print("Cantidad a comprar: ");
        int cant = Integer.parseInt(sc.nextLine());

        if (celularSel.getStock() < cant) {
            System.out.println("Stock insuficiente.");
            return;
        }

        ItemVenta item = new ItemVenta(celularSel, cant);
        Venta v = new Venta(gestor.getMemoriaVentas().size() + 1, clienteSel, List.of(item), LocalDateTime.now());

        gestor.getVentaDAO().guardarVenta(v);
        gestor.getCelularDAO().actualizarStock(celularSel.getId(), celularSel.getStock() - cant);
        gestor.getMemoriaVentas().add(v);

        System.out.printf(">> Venta Exitosa. Total cobrado (+19%% IVA): $%.2f\n", v.getTotal());
    }

    private static void mostrarStockBajo() throws Exception {
        System.out.println("--- CELULARES CON STOCK MENOR A 5 ---");
        gestor.obtenerStockBajo().forEach(System.out::println);
    }
}

