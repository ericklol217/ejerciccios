package animales;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Perro perro = new Perro();

        // Pedir datos al usuario
        System.out.print("Ingrese el nombre del perro: ");
        perro.setNombre(sc.nextLine());

        System.out.print("Ingrese la edad del perro: ");
        perro.setEdad(sc.nextInt());
        sc.nextLine(); // limpiar buffer

        System.out.print("Ingrese la raza del perro: ");
        perro.setRaza(sc.nextLine());

        // Mostrar datos
        System.out.println("\n=== Información del perro ===");
        System.out.println("Nombre: " + perro.getNombre());
        System.out.println("Edad: " + perro.getEdad());
        System.out.println("Raza: " + perro.getRaza());

        sc.close();
    }
}

