package org.example;

public class Transporte {
    private String tipoVehiculo;
    private double salarioConductor;
    private double valorGalon;
    private double cantidadGalones;
    private double valorTonelada;

    public Transporte(String tipoVehiculo, double salarioConductor, double valorGalon, double cantidadGalones, double valorTonelada) {
        this.tipoVehiculo = tipoVehiculo;
        this.salarioConductor = salarioConductor;
        this.valorGalon = valorGalon;
        this.cantidadGalones = cantidadGalones;
        this.valorTonelada = valorTonelada;
    }

    private int obtenerToneladasPorVehiculo() {
        if (tipoVehiculo.equals("camion")) return 10;
        if (tipoVehiculo.equals("turbo")) return 6;
        if (tipoVehiculo.equals("doble_troque")) return 20;
        if (tipoVehiculo.equals("mula")) return 30;
        return 0;
    }

    public double calcularCostos() {
        return salarioConductor + (valorGalon * cantidadGalones);
    }

    public double calcularIngresos() {
        return valorTonelada * obtenerToneladasPorVehiculo();
    }

    public double calcularGanancia() {
        return calcularIngresos() - calcularCostos();
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }
}
