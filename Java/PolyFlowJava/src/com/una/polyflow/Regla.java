package com.una.polyflow;

public abstract class Regla {
    protected String identificador;
    protected String operador;
    protected double umbral;

    public Regla(String identificador, String operador, double umbral) {
        this.identificador = identificador;
        this.operador = operador;
        this.umbral = umbral;
    }

    protected abstract double obtenerValor(Metrica m);

    public boolean evaluar(Metrica m) {
        double valor = obtenerValor(m);
        switch (operador) {
            case ">": return valor > umbral;
            case "<": return valor < umbral;
            case ">=": return valor >= umbral;
            case "<=": return valor <= umbral;
            default: return false;
        }
    }

    public String getIdentificador() { return identificador; }
}