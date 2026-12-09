import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class CuentaAhorrosTest {
   @Test
public void cp1_retiroValidoEnCuentaNormal() {
    CuentaAhorros cuenta = new CuentaAhorros(500.0, LocalDate.of(2026, 1, 15));
    cuenta.retirar(100.0, LocalDate.of(2026, 6, 20));
    assertEquals(400.0, cuenta.getSaldo());
    assertEquals("Normal", cuenta.getCategoria());
}

@Test
public void cp2_antiguedadExactamente5Meses() {
    CuentaAhorros cuenta = new CuentaAhorros(500.0, LocalDate.of(2026, 1, 15));
    cuenta.retirar(100.0, LocalDate.of(2026, 6, 15));
    assertEquals(400.0, cuenta.getSaldo());
    assertEquals("Normal", cuenta.getCategoria());
}

@Test
public void cp3_antiguedadMenorA5Meses() {
    CuentaAhorros cuenta = new CuentaAhorros(500.0, LocalDate.of(2026, 1, 15));
    Exception ex = assertThrows(IllegalArgumentException.class, () -> {
        cuenta.retirar(100.0, LocalDate.of(2026, 6, 14));
    });
    assertEquals("La cuenta debe tener al menos 5 meses de antigüedad para retirar", ex.getMessage());
}

@Test
public void cp4_retiroDejaExactamente20() {
    CuentaAhorros cuenta = new CuentaAhorros(100.0, LocalDate.of(2026, 1, 15));
    cuenta.retirar(80.0, LocalDate.of(2026, 6, 20));
    assertEquals(20.0, cuenta.getSaldo());
    assertEquals("Normal", cuenta.getCategoria());
}

@Test
public void cp5_retiroDejaMenosDe20() {
    CuentaAhorros cuenta = new CuentaAhorros(100.0, LocalDate.of(2026, 1, 15));
    Exception ex = assertThrows(IllegalArgumentException.class, () -> {
        cuenta.retirar(81.0, LocalDate.of(2026, 6, 20));
    });
    assertEquals("El saldo después del retiro no puede ser menor a 20", ex.getMessage());
}

@Test
public void cp6_retiroDeTodoElSaldo() {
    CuentaAhorros cuenta = new CuentaAhorros(100.0, LocalDate.of(2026, 1, 15));
    Exception ex = assertThrows(IllegalArgumentException.class, () -> {
        cuenta.retirar(100.0, LocalDate.of(2026, 6, 20));
    });
    assertEquals("El saldo después del retiro no puede ser menor a 20", ex.getMessage());
}

@Test
public void cp7_cuentaVipQueQuedaEn2500() {
    CuentaAhorros cuenta = new CuentaAhorros(3000.0, LocalDate.of(2026, 1, 15));
    cuenta.retirar(500.0, LocalDate.of(2026, 6, 20));
    assertEquals(2500.0, cuenta.getSaldo());
    assertEquals("VIP", cuenta.getCategoria());
}

@Test
public void cp8_cuentaVipQueBajaDe2500() {
    CuentaAhorros cuenta = new CuentaAhorros(3000.0, LocalDate.of(2026, 1, 15));
    cuenta.retirar(501.0, LocalDate.of(2026, 6, 20));
    assertEquals(2499.0, cuenta.getSaldo());
    assertEquals("Normal", cuenta.getCategoria());
}

@Test
public void cp9_retiroDeCero() {
    CuentaAhorros cuenta = new CuentaAhorros(500.0, LocalDate.of(2026, 1, 15));
    Exception ex = assertThrows(IllegalArgumentException.class, () -> {
        cuenta.retirar(0.0, LocalDate.of(2026, 6, 20));
    });
    assertEquals("El monto a retirar debe ser mayor a 0", ex.getMessage());
}

@Test
public void cp10_retiroConMontoNegativo() {
    CuentaAhorros cuenta = new CuentaAhorros(500.0, LocalDate.of(2026, 1, 15));
    Exception ex = assertThrows(IllegalArgumentException.class, () -> {
        cuenta.retirar(-50.0, LocalDate.of(2026, 6, 20));
    });
    assertEquals("El monto a retirar debe ser mayor a 0", ex.getMessage());
}

@Test
public void cp11_retiroRechazadoNoCambiaSaldoNiCategoria() {
    CuentaAhorros cuenta = new CuentaAhorros(3000.0, LocalDate.of(2026, 1, 15));
    assertThrows(IllegalArgumentException.class, () -> {
        cuenta.retirar(100.0, LocalDate.of(2026, 3, 10));
    });
    assertEquals(3000.0, cuenta.getSaldo());
    assertEquals("VIP", cuenta.getCategoria());
}

@Test
public void cp12_ordenValidacionPriorizaMonto() {
    CuentaAhorros cuenta = new CuentaAhorros(100.0, LocalDate.of(2026, 1, 15));
    Exception ex = assertThrows(IllegalArgumentException.class, () -> {
        cuenta.retirar(-10.0, LocalDate.of(2026, 2, 10));
    });
    assertEquals("El monto a retirar debe ser mayor a 0", ex.getMessage());
}

}