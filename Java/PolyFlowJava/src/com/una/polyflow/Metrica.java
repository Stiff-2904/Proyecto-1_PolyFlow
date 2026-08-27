package com.una.polyflow;

public class Metrica {
    private String estacion;
    private int cantidad;
    private double tempProm, tempMax, tempMin;
    private double precipTotal;
    private double vientoProm, vientoMax;
    private double bateriaProm;

    public Metrica(String estacion, int cantidad, double tempProm, 
            double tempMax, double tempMin, double precipTotal, 
            double vientoProm, double vientoMax, double bateriaProm) {
        this.estacion = estacion;
        this.cantidad = cantidad;
        this.tempProm = tempProm;
        this.tempMax = tempMax;
        this.tempMin = tempMin;
        this.precipTotal = precipTotal;
        this.vientoProm = vientoProm;
        this.vientoMax = vientoMax;
        this.bateriaProm = bateriaProm;
    }

    // Getters
    public String getEstacion() { return estacion; }
    public double getTempProm() { return tempProm; }
    public double getTempMax() { return tempMax; }
    public double getTempMin() { return tempMin; }
    public double getPrecipTotal() { return precipTotal; }
    public double getVientoProm() { return vientoProm; }
    public double getVientoMax() { return vientoMax; }
    public double getBateriaProm() { return bateriaProm; }
}