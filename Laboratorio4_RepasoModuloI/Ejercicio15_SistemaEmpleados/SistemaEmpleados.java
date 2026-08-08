abstract class Empleado {
    protected String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract double calcularPago();
}

class EmpleadoTiempoCompleto extends Empleado {
    private double salarioMensual;

    public EmpleadoTiempoCompleto(String nombre, double salarioMensual) {
        super(nombre);
        setSalarioMensual(salarioMensual);
    }

    public void setSalarioMensual(double salarioMensual) {
        if (salarioMensual <= 0) {
            throw new IllegalArgumentException("El salario mensual debe ser mayor a cero");
        }
        this.salarioMensual = salarioMensual;
    }

    @Override
    public double calcularPago() {
        return salarioMensual;
    }
}

class EmpleadoPorHoras extends Empleado {
    private double horasTrabajadas;
    private double tarifaPorHora;

    public EmpleadoPorHoras(String nombre, double horasTrabajadas, double tarifaPorHora) {
        super(nombre);
        setHorasTrabajadas(horasTrabajadas);
        setTarifaPorHora(tarifaPorHora);
    }

    public void setHorasTrabajadas(double horasTrabajadas) {
        if (horasTrabajadas < 0) {
            throw new IllegalArgumentException("Las horas trabajadas no pueden ser negativas");
        }
        this.horasTrabajadas = horasTrabajadas;
    }

    public void setTarifaPorHora(double tarifaPorHora) {
        if (tarifaPorHora <= 0) {
            throw new IllegalArgumentException("La tarifa por hora debe ser mayor a cero");
        }
        this.tarifaPorHora = tarifaPorHora;
    }

    @Override
    public double calcularPago() {
        return horasTrabajadas * tarifaPorHora;
    }
}

public class SistemaEmpleados {
    public static void main(String[] args) {
        Empleado[] empleados = {
            new EmpleadoTiempoCompleto("Ana Lopez", 6500.00),
            new EmpleadoPorHoras("Carlos Ruiz", 80, 45.00)
        };

        System.out.println("=== Sistema de Empleados ===");
        for (Empleado empleado : empleados) {
            System.out.println(empleado.getNombre() + " - Pago a recibir: Q" + empleado.calcularPago());
        }

        try {
            EmpleadoTiempoCompleto invalido = new EmpleadoTiempoCompleto("Prueba Invalida", -100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear empleado: " + e.getMessage());
        }
    }
}
