import java.time.LocalDate;

public class CuentaAhorros {
    private double saldo;
    private LocalDate fechaApertura;

    public CuentaAhorros(double montoInicial) {
        this.saldo = montoInicial;
        this.fechaApertura = LocalDate.now();
    }

    public double getSaldo() {
        return saldo;
    }

    public String getCategoria() {
        return "Normal";
    }
}