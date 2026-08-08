abstract class Pago {
    protected double monto;

    public Pago(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto del pago debe ser mayor a cero");
        }
        this.monto = monto;
    }

    public double getMonto() {
        return monto;
    }

    public abstract void procesarPago();
}

class PagoTarjeta extends Pago {
    private String numeroTarjeta;

    public PagoTarjeta(double monto, String numeroTarjeta) {
        super(monto);
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public void procesarPago() {
        String ultimosDigitos = numeroTarjeta.substring(numeroTarjeta.length() - 4);
        System.out.println("Pago con tarjeta terminada en " + ultimosDigitos + " por Q" + monto);
    }
}

class PagoEfectivo extends Pago {
    private double montoRecibido;

    public PagoEfectivo(double monto, double montoRecibido) {
        super(monto);
        if (montoRecibido < monto) {
            throw new IllegalArgumentException("El monto recibido es menor al monto a pagar");
        }
        this.montoRecibido = montoRecibido;
    }

    @Override
    public void procesarPago() {
        double cambio = montoRecibido - monto;
        System.out.println("Pago en efectivo de Q" + monto + ", cambio a entregar: Q" + cambio);
    }
}

public class SistemaPagos {
    public static void main(String[] args) {
        Pago[] pagos = {
            new PagoTarjeta(150.50, "4111222233334444"),
            new PagoEfectivo(80.00, 100.00)
        };

        System.out.println("=== Sistema de Pagos ===");
        for (Pago pago : pagos) {
            pago.procesarPago();
        }
    }
}
