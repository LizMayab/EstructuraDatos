
package com.mycompany.tetrisconsola;


public class Tablero {

    private int filas;
    private int columnas;
    private int[][] tablero;

    public Tablero(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        this.tablero = new int[filas][columnas];
    }

    // Método para imprimir el tablero
    public void imprimirTablero() {
        for (int[] fila : tablero) {
            for (int celda : fila) {
                System.out.print(celda == 1 ? "[X]" : " . ");
            }
            System.out.println();
        }
    }

    // Método para colocar una pieza en el tablero en una posición específica
    public boolean colocarPieza(int[][] pieza, int filaInicio, int columnaInicio) {
        int alto = pieza.length;
        int ancho = pieza[0].length;

        // Verificar si la pieza cabe en la posición deseada
        if (filaInicio + alto > filas || columnaInicio + ancho > columnas) {
            System.out.println("La pieza no cabe en esa posición.");
            return false;
        }

        // Colocar la pieza
        for (int i = 0; i < alto; i++) {
            for (int j = 0; j < ancho; j++) {
                if (pieza[i][j] == 1) {
                    tablero[filaInicio + i][columnaInicio + j] = 1;
                }
            }
        }
        return true;
    }

    // Método para rotar una pieza (puede usarse antes de colocarla)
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