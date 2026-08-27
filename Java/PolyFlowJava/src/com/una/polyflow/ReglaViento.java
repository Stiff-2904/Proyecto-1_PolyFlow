package com.una.polyflow;

public class ReglaViento extends Regla {
    public ReglaViento(String identificador, String operador, double umbral) {
        super(identificador, operador, umbral);
    }

    @Override
    protected double obtenerValor(Metrica m) {
        if (identificador.equals("VIENTO_MAX")) return m.getVientoMax();
        return m.getVientoProm();
    }
}