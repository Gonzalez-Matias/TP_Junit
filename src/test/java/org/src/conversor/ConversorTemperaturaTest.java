package org.src.conversor;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConversorTemperaturaTest {

    private final ConversorTemperatura conversor = new ConversorTemperatura();

    @Test
    void testCelsiusAFahrenheit() {
        double resultado_casoBase = conversor.celsiusAFahrenheit(0.0);
        assertEquals(32.0, resultado_casoBase, 0.0001);

        double resultado_casoPositivo = conversor.celsiusAFahrenheit(100.0);
        assertEquals(212.0, resultado_casoPositivo, 0.0001);

        double resultado_casoNegativo = conversor.celsiusAFahrenheit(-40.0);
        assertEquals(-40.0, resultado_casoNegativo, 0.0001);

        double resultado_conDecimal = conversor.celsiusAFahrenheit(36.6);
        assertEquals(97.88, resultado_conDecimal, 0.0001);
    }

    @Test
    void testFahrenheitACelsius() {
        double resultado_casoBase = conversor.fahrenheitACelsius(32.0);
        assertEquals(0.0, resultado_casoBase, 0.0001);

        double resultado_casoPositivo = conversor.fahrenheitACelsius(212.0);
        assertEquals(100.0, resultado_casoPositivo, 0.0001);

        double resultado_casoNegativo = conversor.fahrenheitACelsius(-40.0);
        assertEquals(-40.0, resultado_casoNegativo, 0.0001);

        double resultado_conDecimal = conversor.fahrenheitACelsius(98.6);
        assertEquals(37.0, resultado_conDecimal, 0.0001);
    }
}
