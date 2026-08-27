package com.una.polyflow;

import java.io.*;
import java.util.*;

public class ParserReglas {
    
    public static Regla crearRegla(String identificador, String operador, double umbral) {
        switch (identificador) {
            case "TEMP_PROM":
            case "TEMP_MAX":
                return new ReglaTemperatura(identificador, operador, umbral);
            case "LLUVIA_INTENSA":
                return new ReglaPrecipitacion("PRECIP_TOTAL", operador, umbral);
            case "VIENTO_FUERTE":
            case "VIENTO_MAX":
                return new ReglaViento(identificador, operador, umbral);
            case "BATERIA_BAJA":
                return new ReglaBateria("BATERIA_PROM", operador, umbral);
            default:
                throw new IllegalArgumentException("Identificador desconocido: " + identificador);
        }
    }

    public static List<Regla> parsear(String rutaArchivo) throws IOException {
        List<Regla> reglas = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(rutaArchivo));
        String linea;
        
        while ((linea = br.readLine()) != null) {
            linea = linea.trim();
            if (linea.isEmpty()) continue;
            
            String[] partes = linea.split("\\s+");
            
            if (partes.length == 3) {
                String id = partes[0];
                String op = partes[1];
                double val = Double.parseDouble(partes[2]);
                reglas.add(crearRegla(id, op, val));
            } else {
                System.err.println("Error de sintaxis en regla: " + linea);
            }
        }
        br.close();
        return reglas;
    }
}