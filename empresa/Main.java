package empresa;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Gerente gerente = new Gerente();

        // Pedir datos al usuario
        System.out.print("Ingrese el nombre del gerente: ");
        gerente.setNombre(sc.nextLine());

        System.out.print("Ingrese el salario del gerente: ");
        gerente.setSalario(sc.nextDouble());
        sc.nextLine(); // limpiar buffer

        System.out.print("Ingrese el departamento del gerente: ");
        gerente.setDepartamento(sc.nextLine());

        // Mostrar datos
        System.out.println("\n=== Información del Gerente ===");
        System.out.println("Nombre: " + gerente.getNombre());
        System.out.println("Salario: " + gerente.getSalario());
        System.out.println("Departamento: " + gerente.getDepartamento());

        sc.close();
    }
}
