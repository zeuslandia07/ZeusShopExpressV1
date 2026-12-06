package com.zeusshop.modelo;


import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;


class ProductoTest {


    private static Validator validator;


    @BeforeAll
    static void iniciar() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }


    @Test
    void nombreValido_noGeneraErrores() {
        Producto p = new Producto();
        p.setNombre("Teclado mecanico RGB");
        assertTrue(validator.validateProperty(p, "nombre").isEmpty());
    }


    @Test
    void nombreVacio_generaError() {
        Producto p = new Producto();
        p.setNombre("");
        assertFalse(validator.validateProperty(p, "nombre").isEmpty());
    }


    @Test
    void nombreDe160Caracteres_generaError() {
        Producto p = new Producto();
        p.setNombre("a".repeat(160));
        assertFalse(validator.validateProperty(p, "nombre").isEmpty());
    }


    @Test
    void precioNegativo_generaError() {
        Producto p = new Producto();
        p.setPrecio(new BigDecimal("-100"));
        assertFalse(validator.validateProperty(p, "precio").isEmpty());
    }

    @Test
    void nombreConCaracteresEspeciales_noRompeElSistema() {
        Producto p = new Producto();
        p.setNombre("@#$%&*");
        assertDoesNotThrow(() -> validator.validateProperty(p, "nombre"));
    }
}