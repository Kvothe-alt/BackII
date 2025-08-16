package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        if (args.length < 5) {
            System.out.println("⚠️ Debes ingresar: tipoVehiculo salarioConductor valorGalon cantidadGalones valorTonelada");
            return;
        }

        String tipoVehiculo = args[0];
        double salarioConductor = Double.parseDouble(args[1]);
        double valorGalon = Double.parseDouble(args[2]);
        double cantidadGalones = Double.parseDouble(args[3]);
        double valorTonelada = Double.parseDouble(args[4]);

        Transporte transporte = new Transporte(tipoVehiculo, salarioConductor, valorGalon, cantidadGalones, valorTonelada);

        System.out.println("Vehículo: " + transporte.getTipoVehiculo());
        System.out.println("Costos: $" + transporte.calcularCostos());
        System.out.println("Ingresos: $" + transporte.calcularIngresos());
        System.out.println("Ganancia: $" + transporte.calcularGanancia());
    }
}