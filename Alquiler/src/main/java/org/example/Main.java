package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Alquiler alquiler = new Alquiler();

        System.out.println("=== Cálculo de Alquiler de Apartamento ===");
        System.out.print("Ingrese el valor del día por persona: ");
        double valorDia = sc.nextDouble();

        System.out.print("Ingrese la cantidad de personas: ");
        int personas = sc.nextInt();

        System.out.print("Ingrese la cantidad de días: ");
        int dias = sc.nextInt();

        System.out.println("Seleccione la zona de destino:");
        System.out.println("1. Área Metropolitana");
        System.out.println("2. Oriente");
        System.out.println("3. Costa Atlántica");
        System.out.println("4. San Andrés");
        int opcion = sc.nextInt();

        double resultado = 0;

        switch (opcion) {
            case 1:
                resultado = alquiler.calcularAlquiler(valorDia, personas, dias);
                break;

            case 2:
                resultado = alquiler.calcularAlquiler(valorDia, personas, dias, true);
                break;

            case 3:
                System.out.print("Ingrese el valor del pasaje aéreo por persona: ");
                double pasajeCosta = sc.nextDouble();
                resultado = alquiler.calcularAlquiler(valorDia, personas, dias, pasajeCosta);
                break;

            case 4:
                System.out.print("Ingrese el valor del pasaje aéreo por persona: ");
                double pasajeSanAndres = sc.nextDouble();
                resultado = alquiler.calcularAlquiler(valorDia, personas, dias, pasajeSanAndres, true);
                break;

            default:
                System.out.println("Opción no válida.");
                System.exit(0);
        }

        System.out.println("El valor total del alquiler es: $" + resultado);
    }
}