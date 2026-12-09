import java.time.LocalDate;

public class CuentaAhorros {
    private double saldo;
    private LocalDate fechaApertura;

    public CuentaAhorros(double montoInicial) {
        this.saldo = montoInicial;
        this.fechaApertura = LocalDate.now();
    }

    public CuentaAhorros(double montoInicial, LocalDate fechaApertura) {
    this.saldo = montoInicial;
    this.fechaApertura = fechaApertura;
    }
    
   public void retirar(double monto, LocalDate fechaRetiro) {
    LocalDate fechaMinimaRetiro = this.fechaApertura.plusMonths(5);
        if (fechaRetiro.isBefore(fechaMinimaRetiro)) {
        throw new IllegalArgumentException("La cuenta debe tener al menos 5 meses de antigüedad para retirar");
        }
        if ((this.saldo - monto) < 20.0) {
        throw new IllegalArgumentException("El saldo después del retiro no puede ser menor a 20");
        }
    this.saldo -= monto;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getCategoria() {
        return "Normal";
    }
}