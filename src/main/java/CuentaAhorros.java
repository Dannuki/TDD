import java.time.LocalDate;

public class CuentaAhorros {
    private double saldo;
    private LocalDate fechaApertura;
    private static final int MESES_ANTIGUEDAD_MINIMA = 5;
    private static final double SALDO_MINIMO_PERMITIDO = 20.0;
    private static final double SALDO_MINIMO_VIP = 2500.0;

    public CuentaAhorros(double montoInicial) {
        this.saldo = montoInicial;
        this.fechaApertura = LocalDate.now();
    }

    public CuentaAhorros(double montoInicial, LocalDate fechaApertura) {
    this.saldo = montoInicial;
    this.fechaApertura = fechaApertura;
    }

    public void retirar(double monto, LocalDate fechaRetiro) {
        if (monto <= 0) {
        throw new IllegalArgumentException("El monto a retirar debe ser mayor a 0");
}
        LocalDate fechaMinimaRetiro = this.fechaApertura.plusMonths(MESES_ANTIGUEDAD_MINIMA);
        if (fechaRetiro.isBefore(fechaMinimaRetiro)) {
            throw new IllegalArgumentException("La cuenta debe tener al menos 5 meses de antigüedad para retirar");
        }

        if ((this.saldo - monto) < SALDO_MINIMO_PERMITIDO) {
            throw new IllegalArgumentException("El saldo después del retiro no puede ser menor a 20");
        }
        
        this.saldo -= monto;
    }

    public double getSaldo() {
        return saldo;
    }
    
    public String getCategoria() {
        return this.saldo >= SALDO_MINIMO_VIP ? "VIP" : "Normal";
    }
}