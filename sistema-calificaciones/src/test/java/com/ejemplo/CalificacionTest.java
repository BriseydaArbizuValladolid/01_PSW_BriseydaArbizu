package com.ejemplo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalificacionTest {

    private Calificacion calificacion;

    @BeforeEach
    void setUp() {
        calificacion = new Calificacion();
    }

    // ==========================================
    // PRUEBAS DE: calcularPromedio()
    // ==========================================

    @Test
    @DisplayName("Caso 1: Promedio de 15, 14, 16 debe ser 15")
    void testCalcularPromedioCaso1() {
        double resultado = calificacion.calcularPromedio(15, 14, 16);
        assertEquals(15.0, resultado, 0.001);
    }

    @Test
    @DisplayName("Caso 2: Promedio de 10, 12, 14 debe ser 12")
    void testCalcularPromedioCaso2() {
        double resultado = calificacion.calcularPromedio(10, 12, 14);
        assertEquals(12.0, resultado, 0.001);
    }

    @Test
    @DisplayName("Caso 3: Promedio de 20, 18, 16 debe ser 18")
    void testCalcularPromedioCaso3() {
        double resultado = calificacion.calcularPromedio(20, 18, 16);
        assertEquals(18.0, resultado, 0.001);
    }

    // ==========================================
    // PRUEBAS DE: estaAprobado()
    // ==========================================

    @Test
    @DisplayName("Caso 4: Promedio 15 debe retornar true (Aprobado)")
    void testEstaAprobadoCaso4() {
        assertTrue(calificacion.estaAprobado(15.0));
    }

    @Test
    @DisplayName("Caso 5: Promedio 13 (Límite) debe retornar true (Aprobado)")
    void testEstaAprobadoCaso5() {
        assertTrue(calificacion.estaAprobado(13.0));
    }

    @Test
    @DisplayName("Caso 6: Promedio 12 debe retornar false (Desaprobado)")
    void testEstaAprobadoCaso6() {
        assertFalse(calificacion.estaAprobado(12.0));
    }

    @Test
    @DisplayName("Caso 7: Promedio 05 debe retornar false (Desaprobado)")
    void testEstaAprobadoCaso7() {
        assertFalse(calificacion.estaAprobado(5.0));
    }

    // ==========================================
    // RETO: OCTAVO CASO DE PRUEBA ADICIONAL
    // ==========================================

    @Test
    @DisplayName("Caso 8 (Reto): Promedio 12.99 debe retornar false (Límite inferior cercano)")
    void testEstaAprobadoCaso8Reto() {
        assertFalse(calificacion.estaAprobado(12.99));
    }

    // ==========================================
    // NUEVAS PRUEBAS: calcularPrecioFinal()
    // ==========================================

    @Test
    @DisplayName("Caso 1 Descuento: Precio 100 con 10% debe ser 90")
    void testCalcularPrecioFinalCaso1() {
        double resultado = calificacion.calcularPrecioFinal(100, 10);
        assertEquals(90.0, resultado, 0.001);
    }

    @Test
    @DisplayName("Caso 2 Descuento: Precio 200 con 20% debe ser 160")
    void testCalcularPrecioFinalCaso2() {
        double resultado = calificacion.calcularPrecioFinal(200, 20);
        assertEquals(160.0, resultado, 0.001);
    }

    @Test
    @DisplayName("Caso 3 Descuento: Precio 50 con 0% debe ser 50")
    void testCalcularPrecioFinalCaso3() {
        double resultado = calificacion.calcularPrecioFinal(50, 0);
        assertEquals(50.0, resultado, 0.001);
    }

    @Test
    @DisplayName("Caso 4 Descuento: Precio 500 con 50% debe ser 250")
    void testCalcularPrecioFinalCaso4() {
        double resultado = calificacion.calcularPrecioFinal(500, 50);
        assertEquals(250.0, resultado, 0.001);
    }

    @Test
    @DisplayName("Caso 5 Descuento (Reto): Precio 100 con 25% de descuento (Descuento de Temporada)")
    void testCalcularPrecioFinalCaso5Reto() {
        // Se prueba un descuento del 25%, estándar para ofertas de temporada
        double resultado = calificacion.calcularPrecioFinal(100, 25);
        assertEquals(75.0, resultado, 0.001);
    }
}