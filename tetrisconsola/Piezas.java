package com.mycompany.tetrisconsola;

public class Piezas {

    // Atributos: matrices que representan las piezas de Tetris
    public int[][] piezaL = {
        {1, 0},
        {1, 0},
        {1, 1}
    };

    public int[][] piezaLinea = {
        {1},
        {1},
        {1},
        {1}
    };

    public int[][] piezaCuadrado = {
        {1, 1},
        {1, 1}
    };

    public int[][] piezaT = {
        {1, 1, 1},
        {0, 1, 0}
    };

    public int[][] piezaS = {
        {0, 1, 1},
        {1, 1, 0}
    };

    public int[][] piezaZ = {
        {1, 1, 0},
        {0, 1, 1}
    };

    // Método para imprimir una pieza
    public void imprimirPieza(int[][] pieza) {
        for (int[] fila : pieza) {
            for (int celda : fila) {
                System.out.print(celda == 1 ? "[X]" : "   ");
            }
            System.out.println();
        }
    }

    // Método para rotar una pieza 90° a la derecha
    public int[][] rotarPieza(int[][] pieza) {
        int filas = pieza.length;
        int columnas = pieza[0].length;
        int[][] rotada = new int[columnas][filas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                rotada[j][filas - 1 - i] = pieza[i][j];
            }
        }
        return rotada;
    }

   
}