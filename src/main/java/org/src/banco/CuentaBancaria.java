package org.src.banco;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;

@Getter
public class CuentaBancaria {
    private static final AtomicLong generadorId = new AtomicLong(10000);
    private final Long numeroCuenta;
    private final Cliente titular;
    private double saldo = 0;
    private final TipoCuentaBancaria tipoCuenta;
    private final Moneda moneda;
    private final LocalDateTime fechaHoraApertura;


    @Builder
    public CuentaBancaria (Cliente titular, TipoCuentaBancaria tipoCuenta, Moneda moneda) {
        if (titular == null) {
            throw new NullPointerException("El cliente no puede ser nulo");
        }
        this.numeroCuenta = generadorId.incrementAndGet();
        this.titular = titular;
        this.tipoCuenta = (tipoCuenta == null) ? TipoCuentaBancaria.AHORRO : tipoCuenta;
        this.moneda = (moneda == null) ? Moneda.PESO_ARG : moneda;
        this.fechaHoraApertura = LocalDateTime.now();
    }

    public void depositarDinero(Moneda moneda, double cantidadTotal) {
        if (moneda != this.moneda) {
            throw new IllegalArgumentException("La mondea ingresada no coincide con la de la cuenta");
        }
        if ( cantidadTotal <= 0.0) {
            throw new IllegalArgumentException("El monto ingresado debe ser positivo");
        } else {
            this.saldo += cantidadTotal;
        }
    }

    public void retirarDinero(Moneda moneda, double cantidadTotal) {
        if (moneda != this.moneda) {
            throw new IllegalArgumentException("La mondea ingresada no coincide con la de la cuenta");
        }
        if ( cantidadTotal > this.saldo) {
            throw new IllegalArgumentException("El monto ingresado es mayor al saldo disponible");
        } else if (cantidadTotal < 0.0) {
            throw new IllegalArgumentException("El monto ingresado debe ser positivo");
        } else {
            this.saldo -= cantidadTotal;
        }
    }
}
