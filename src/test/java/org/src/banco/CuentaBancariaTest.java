package org.src.banco;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class CuentaBancariaTest {

    private CuentaBancaria cuentaBancaria;

    @BeforeEach
    void setUp() {
        Cliente clienteGenerado = Cliente.builder()
                .nombre("Juan")
                .apellido("Pérez")
                .dni("12345678")
                .fechaNacimiento(LocalDate.of(1990, 5, 20))
                .build();

        this.cuentaBancaria = CuentaBancaria.builder()
                .titular(clienteGenerado)
                .moneda(Moneda.PESO_ARG)
                .tipoCuenta(TipoCuentaBancaria.AHORRO)
                .build();
    }

    @Test
    void testDepositarDinero() {
        double dineroADep_casoBase = 1000.0;
        this.cuentaBancaria.depositarDinero(Moneda.PESO_ARG, dineroADep_casoBase);
        assertEquals(dineroADep_casoBase, this.cuentaBancaria.getSaldo());

        double dineroADep_conDecimal = 100.123;
        double resultadoEsperado = dineroADep_casoBase + dineroADep_conDecimal;
        this.cuentaBancaria.depositarDinero(Moneda.PESO_ARG, dineroADep_conDecimal);
        assertEquals(resultadoEsperado, this.cuentaBancaria.getSaldo(), 0.001);

        double dineroADep_cantNegativa = -5000.0;
        assertThrows(IllegalArgumentException.class, () -> {
            this.cuentaBancaria.depositarDinero(Moneda.PESO_ARG, dineroADep_cantNegativa);
        });
    }

    @Test
    void testRetirarDinero() {
        double dineroInicial = 10000.0;
        this.cuentaBancaria.depositarDinero(Moneda.PESO_ARG, dineroInicial);

        double dineroARet_casoBase = 1234.0;
        this.cuentaBancaria.retirarDinero(Moneda.PESO_ARG, dineroARet_casoBase);
        double resultadoEsperado = dineroInicial - dineroARet_casoBase;
        assertEquals(resultadoEsperado, this.cuentaBancaria.getSaldo());

        double dineroARet_conDecimal = 2345.72;
        this.cuentaBancaria.retirarDinero(Moneda.PESO_ARG, dineroARet_conDecimal);
        resultadoEsperado -= dineroARet_conDecimal;
        assertEquals(resultadoEsperado, this.cuentaBancaria.getSaldo(), 0.001);

        double dineroARet_cantInsuficiente = 10001.0;
        assertThrows(IllegalArgumentException.class, () -> {
            this.cuentaBancaria.retirarDinero(Moneda.PESO_ARG, dineroARet_cantInsuficiente);
        });

        double dineroARet_cantNegativa = -100.0;
        assertThrows(IllegalArgumentException.class, () -> {
            this.cuentaBancaria.retirarDinero(Moneda.PESO_ARG, dineroARet_cantNegativa);
        });
    }
}