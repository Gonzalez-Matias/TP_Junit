package org.src.banco;

import lombok.Getter;

@Getter
public enum TipoCuentaBancaria {
    AHORRO("Cuenta de Ahorro"),
    CORRIENTE("Cuenta Corriente"),
    DIGITAL("Cuenta de Ahorro digital");


    private final String descripcion;

    TipoCuentaBancaria(String descripcion) {
        this.descripcion = descripcion;
    }
}
