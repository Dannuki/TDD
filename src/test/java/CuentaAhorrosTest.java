import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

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

}