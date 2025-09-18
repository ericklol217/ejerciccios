package geometria;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Circulo circulo = new Circulo();

        // Pedir datos
        System.out.print("Ingrese el color del círculo: ");
        circulo.setColor(sc.nextLine());

        System.out.print("Ingrese el radio del círculo: ");
        circulo.setRadio(sc.nextDouble());

        // Mostrar datos
        System.out.println("\n=== Información del Círculo ===");
        System.out.println("Color: " + circulo.getColor());
        System.out.println("Radio: " + circulo.getRadio());

        sc.close();
    }
}
