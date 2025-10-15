package org.src.banco;

import lombok.Getter;

@Getter
public enum Moneda {
    PESO_ARG("Peso Argentinos"),
    USD("Dólar"),
    EUR("Euro");


    private final String descripcion;

    Moneda(String descripcion) {
        this.descripcion = descripcion;
    }
}
