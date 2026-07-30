/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tecnostore.util;

import java.util.regex.Pattern;
/**
 *
 * @author Dana
 */
public class Validador {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    public static boolean esCorreoValido(String correo) {
        return correo != null && EMAIL_PATTERN.matcher(correo).matches();
    }

    public static boolean esPositivo(double valor) {
        return valor > 0;
    }
}
