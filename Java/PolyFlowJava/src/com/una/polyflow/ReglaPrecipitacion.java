package com.una.polyflow;

public class ReglaPrecipitacion extends Regla {
    public ReglaPrecipitacion(String identificador, String operador, double umbral) {
        super(identificador, operador, umbral);
    }

    @Override
    protected double obtenerValor(Metrica m) {
        return m.getPrecipTotal();
    }
}