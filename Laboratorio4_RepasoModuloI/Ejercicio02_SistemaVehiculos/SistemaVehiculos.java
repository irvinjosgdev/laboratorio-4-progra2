class Vehiculo {
    private String marca;
    private String modelo;
    private int anio;

    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        setAnio(anio);
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio < 1900) {
            throw new IllegalArgumentException("El anio del vehiculo no es valido");
        }
        this.anio = anio;
    }

    public void mostrarDatos() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Anio: " + anio);
    }
}

class Carro extends Vehiculo {
    private int numeroPuertas;

    public Carro(String marca, String modelo, int anio, int numeroPuertas) {
        super(marca, modelo, anio);
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Tipo: Carro, Numero de puertas: " + numeroPuertas);
    }
}

class Moto extends Vehiculo {
    private int cilindrada;

    public Moto(String marca, String modelo, int anio, int cilindrada) {
        super(marca, modelo, anio);
        this.cilindrada = cilindrada;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Tipo: Moto, Cilindrada: " + cilindrada + "cc");
    }
}

public class SistemaVehiculos {
    public static void main(String[] args) {
        Vehiculo[] vehiculos = {
            new Carro("Toyota", "Corolla", 2022, 4),
            new Moto("Yamaha", "FZ", 2021, 150)
        };

        System.out.println("=== Sistema de Vehiculos ===");
        for (Vehiculo vehiculo : vehiculos) {
            vehiculo.mostrarDatos();
            System.out.println("-----");
        }
    }
}
