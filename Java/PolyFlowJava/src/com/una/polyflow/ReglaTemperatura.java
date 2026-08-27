package com.una.polyflow;

public class ReglaTemperatura extends Regla {
    public ReglaTemperatura(String identificador, String operador, double umbral) {
        super(identificador, operador, umbral);
    }

    @Override
    protected double obtenerValor(Metrica m) {
        if (identificador.equals("TEMP_MAX")) return m.getTempMax();
        return m.getTempProm();
    }
}