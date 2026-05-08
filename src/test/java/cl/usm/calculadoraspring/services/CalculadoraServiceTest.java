package cl.usm.calculadoraspring.services;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraServiceTest {

    private final CalculadoraService calculadoraService = new CalculadoraService();

    @Test
    public void testSumar() {
        double resultado = calculadoraService.calcular("+", 5.0, 3.0);
        assertEquals(8.0, resultado, "5 + 3 debería ser 8");
    }

    @Test
    public void testRestar() {
        double resultado = calculadoraService.calcular("-", 5.0, 3.0);
        assertEquals(2.0, resultado, "5 - 3 debería ser 2");
    }

    @Test
    public void testMultiplicar() {
        double resultado = calculadoraService.calcular("*", 5.0, 3.0);
        assertEquals(15.0, resultado, "5 * 3 debería ser 15");
    }

    @Test
    public void testDividir() {
        double resultado = calculadoraService.calcular("/", 6.0, 3.0);
        assertEquals(2.0, resultado, "6 / 3 debería ser 2");
    }

    @Test
    public void testDividirPorCero() {
        NumberFormatException exception = assertThrows(NumberFormatException.class, () -> {
            calculadoraService.calcular("/", 5.0, 0.0);
        });
        assertEquals("Division by zero", exception.getMessage());
    }

    @Test
    public void testOperacionInvalida() {
        NumberFormatException exception = assertThrows(NumberFormatException.class, () -> {
            calculadoraService.calcular("x", 5.0, 3.0);
        });
        assertEquals("Operacion invalida", exception.getMessage());
    }
}
