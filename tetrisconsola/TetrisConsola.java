package com.mycompany.tetrisconsola;

public class TetrisConsola {

    public static void main(String[] args) {
        Tablero tablero = new Tablero(10, 10);
        ElegirPieza pieza = new ElegirPieza();

        System.out.println("Tablero vacío:");
        tablero.imprimirTablero();

        System.out.println("\nSeleccionando una pieza aleatoria:");
        int[][] piezaAleatoria = pieza.obtenerPiezaAleatoria();
        int[][] piezaRotada = pieza.piezas.rotarPieza(piezaAleatoria);

        pieza.piezas.imprimirPieza(piezaAleatoria);
        System.out.println("\nRotada:");
        pieza.piezas.imprimirPieza(piezaRotada);

        tablero.colocarPieza(piezaRotada, 0, 0);
        System.out.println("\nEstado del tablero:");
        tablero.imprimirTablero();
    }
}
