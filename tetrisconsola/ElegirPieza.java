package com.mycompany.tetrisconsola;

import java.util.Random;

public class ElegirPieza {

    public Piezas piezas;
    private Random random;

    public ElegirPieza() {
        piezas = new Piezas();
        random = new Random();
    }

    // Método para obtener una pieza aleatoria
    public int[][] obtenerPiezaAleatoria() {
        int seleccion = random.nextInt(6); // Hay 6 tipos de piezas
        switch (seleccion) {
            case 0:
                return piezas.piezaL;
            case 1:
                return piezas.piezaLinea;
            case 2:
                return piezas.piezaCuadrado;
            case 3:
                return piezas.piezaT;
            case 4:
                return piezas.piezaS;
            case 5:
                return piezas.piezaZ;
            default:
                return piezas.piezaCuadrado; // Fallback
        }

    }
}
