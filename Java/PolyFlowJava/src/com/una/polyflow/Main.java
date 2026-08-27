package com.una.polyflow;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("[JAVA] Iniciando Motor de Reglas...");
            
            List<Metrica> metricas = leerMetricas("metricas.csv");
            System.out.println("[JAVA] " + metricas.size() + " estaciones cargadas.");

            List<Regla> reglas = ParserReglas.parsear("reglas.txt"); 
            System.out.println("[JAVA] " + reglas.size() + " reglas cargadas.");

            List<String> alertas = new ArrayList<>();
            
            for (Metrica m : metricas) {
                for (Regla r : reglas) {
                    if (r.evaluar(m)) {
                        double valor = 0;
                        if(r instanceof ReglaTemperatura) valor = ((ReglaTemperatura)r).obtenerValor(m);
                        alertas.add(m.getEstacion() + "|" + r.getIdentificador() + "|" + "ALERTA");
                        System.out.println("   -> Alerta: " + m.getEstacion() + " activó " + r.getIdentificador());
                    }
                }
            }

            escribirAlertas("../../c++/Verficacion_Integridad/Verficacion_Integridad/alertas.txt", alertas);
            System.out.println("[JAVA] Pipeline Java completado. alertas.txt generado.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static List<Metrica> leerMetricas(String archivo) throws IOException {
        List<Metrica> lista = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(archivo));
        br.readLine();
        
        String linea;
        while ((linea = br.readLine()) != null) {
            String[] p = linea.split(",");
            Metrica m = new Metrica(
                p[0].trim(), Integer.parseInt(p[1].trim()), Double.parseDouble(p[2].trim()),
                Double.parseDouble(p[3].trim()), Double.parseDouble(p[4].trim()),
                Double.parseDouble(p[5].trim()), Double.parseDouble(p[6].trim()),
                Double.parseDouble(p[7].trim()), Double.parseDouble(p[8].trim())
            );
            lista.add(m);
        }
        br.close();
        return lista;
    }

    private static void escribirAlertas(String archivo, List<String> alertas) throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(archivo));
        for (String a : alertas) {
            pw.println(a);
        }
        pw.close();
    }
}