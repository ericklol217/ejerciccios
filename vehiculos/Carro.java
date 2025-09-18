public class Carro extends Vehiculo {
    private int numeroPuertas;

    public Carro(String marca, String modelo, int anio, int numeroPuertas) {
        super(marca, modelo, anio);
        this.numeroPuertas = numeroPuertas;
    }

    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public void mostrarInfo() {
        System.out.println("=== Información del carro ===");
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Año: " + getAnio());
        System.out.println("Número de puertas: " + numeroPuertas);
    }
}
