abstract class Producto {
    protected String nombre;
    protected double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        setPrecio(precio);
    }

    public void setPrecio(double precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a cero");
        }
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract double calcularPrecioFinal();

    public abstract void mostrarInformacion();
}

class ProductoFisico extends Producto {
    private double costoEnvio;

    public ProductoFisico(String nombre, double precio, double costoEnvio) {
        super(nombre, precio);
        this.costoEnvio = costoEnvio;
    }

    @Override
    public double calcularPrecioFinal() {
        return precio + costoEnvio;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Producto fisico: " + nombre + ", Precio: Q" + precio
            + ", Envio: Q" + costoEnvio + ", Total: Q" + calcularPrecioFinal());
    }
}

class ProductoDigital extends Producto {
    private double tamanoArchivoMB;

    public ProductoDigital(String nombre, double precio, double tamanoArchivoMB) {
        super(nombre, precio);
        this.tamanoArchivoMB = tamanoArchivoMB;
    }

    @Override
    public double calcularPrecioFinal() {
        return precio;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Producto digital: " + nombre + ", Precio: Q" + precio
            + ", Tamano: " + tamanoArchivoMB + "MB, Total: Q" + calcularPrecioFinal());
    }
}

public class SistemaProductos {
    public static void main(String[] args) {
        Producto[] productos = {
            new ProductoFisico("Teclado mecanico", 250.00, 30.00),
            new ProductoDigital("Curso de Java", 180.00, 850.00)
        };

        System.out.println("=== Sistema de Productos ===");
        for (Producto producto : productos) {
            producto.mostrarInformacion();
        }
    }
}
