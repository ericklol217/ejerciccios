package tienda;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Alimento alimento = new Alimento();

        // Pedir datos al usuario
        System.out.print("Ingrese el nombre del alimento: ");
        alimento.setNombre(sc.nextLine());

        System.out.print("Ingrese el precio del alimento: ");
        alimento.setPrecio(sc.nextDouble());
        sc.nextLine(); // limpiar buffer

        System.out.print("Ingrese la fecha de vencimiento (dd/mm/aaaa): ");
        alimento.setFechaVencimiento(sc.nextLine());

        // Mostrar datos
        System.out.println("\n=== Información del Alimento ===");
        System.out.println("Nombre: " + alimento.getNombre());
        System.out.println("Precio: " + alimento.getPrecio());
        System.out.println("Fecha de vencimiento: " + alimento.getFechaVencimiento());

        sc.close();
    }
}
