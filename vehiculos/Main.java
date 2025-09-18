import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la marca del carro: ");
        String marca = sc.nextLine();

        System.out.print("Ingrese el modelo del carro: ");
        String modelo = sc.nextLine();

        System.out.print("Ingrese el año del carro: ");
        int anio = sc.nextInt();

        System.out.print("Ingrese el número de puertas: ");
        int numeroPuertas = sc.nextInt();

        Carro carro = new Carro(marca, modelo, anio, numeroPuertas);
        carro.mostrarInfo();

        sc.close();
    }
}
