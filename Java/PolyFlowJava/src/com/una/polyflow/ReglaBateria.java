package com.una.polyflow;

public class ReglaBateria extends Regla {
    public ReglaBateria(String identificador, String operador, double umbral) {
        super(identificador, operador, umbral);
    }

    @Override
    protected double obtenerValor(Metrica m) {
        return m.getBateriaProm();
    }
}