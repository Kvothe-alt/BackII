package org.example;

public class Alquiler {
    // Caso 1: Área Metropolitana
    public double calcularAlquiler(double valorDiaPorPersona, int cantidadPersonas, int dias) {
        return valorDiaPorPersona * cantidadPersonas * dias;
    }

    // Caso 2: Oriente (10% recargo)
    public double calcularAlquiler(double valorDiaPorPersona, int cantidadPersonas, int dias, boolean esOriente) {
        double base = valorDiaPorPersona * cantidadPersonas * dias;
        if (esOriente) {
            base = base + (base * 0.10); // 10% extra
        }
        return base;
    }

    // Caso 3: Costa Atlántica (incluye pasaje aéreo)
    public double calcularAlquiler(double valorDiaPorPersona, int cantidadPersonas, int dias, double valorPasaje) {
        double base = valorDiaPorPersona * cantidadPersonas * dias;
        double pasajes = valorPasaje * cantidadPersonas;
        return base + pasajes;
    }

    // Caso 4: San Andrés (pasaje aéreo + tasa aeroportuaria)
    public double calcularAlquiler(double valorDiaPorPersona, int cantidadPersonas, int dias, double valorPasaje, boolean esSanAndres) {
        double base = valorDiaPorPersona * cantidadPersonas * dias;
        double pasajes = valorPasaje * cantidadPersonas;
        double tasa = 50000 * cantidadPersonas; // tasa fija
        if (esSanAndres) {
            return base + pasajes + tasa;
        }
        return base;
    }
}
