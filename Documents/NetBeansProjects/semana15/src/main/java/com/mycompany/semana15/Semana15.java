/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana15;

import java.util.HashMap;

/**
 *
 * @author PC
 */
public class Semana15 {

    public static void main(String[] args) {
        HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre", "Jeremy Guevara");
        informacionPersonal.put("edad", 26);
        informacionPersonal.put("ciudad", "Pastaza");
        
        informacionPersonal.put("ciudad", "Puyo");
        informacionPersonal.put("profesion", "Servidor Publico");
        
        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.putIfAbsent("telefono", "0999037431");
        }
        
        informacionPersonal.remove("edad");
        
        
       System.out.println("Contenido del HashMap:");
        System.out.println(informacionPersonal);
    }
}
