package com.ejemplo;

public class Calificacion {

    // Método para calcular el promedio de 3 notas
    public double calcularPromedio(double nota1, double nota2, double nota3) {
        return (nota1 + nota2 + nota3) / 3.0;
    }

    // Método para verificar si la nota/promedio es aprobatoria (mínimo 13)
    public boolean estaAprobado(double promedio) {
        return promedio >= 13.0;
    }

    // Nuevo método agregado
    public double calcularPrecioFinal(double precio, double descuento) {
        return precio - (precio * descuento / 100);
    }
}