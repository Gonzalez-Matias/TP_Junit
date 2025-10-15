package org.src.banco;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void testBuilderNulos() {
        assertThrows(NullPointerException.class, () -> {
            Cliente.builder()
                    .nombre(null)
                    .dni("12345678")
                    .apellido("López")
                    .fechaNacimiento(LocalDate.of(1971, 2, 17))
                    .build();
        });

        assertThrows(NullPointerException.class, () -> {
            Cliente.builder()
                    .nombre("Lucas")
                    .dni("12345678")
                    .apellido(null)
                    .fechaNacimiento(LocalDate.of(1971, 2, 17))
                    .build();
        });

        assertThrows(NullPointerException.class, () -> {
            Cliente.builder()
                    .nombre("Lucas")
                    .dni("12345678")
                    .apellido("López")
                    .fechaNacimiento(null)
                    .build();
        });

        assertThrows(NullPointerException.class, () -> {
            Cliente.builder()
                    .nombre("Lucas")
                    .dni(null)
                    .apellido("López")
                    .fechaNacimiento(LocalDate.of(1971, 2, 17))
                    .build();
        });
    }
}