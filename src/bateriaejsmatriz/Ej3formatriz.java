package bateriaejsmatriz;

import bateriaejsrepetido.random;

import java.util.Random;
import java.util.Scanner;

public class Ej3formatriz {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int filas = 5;
        int columnas = 5;
         int impares = 49;
        
        int matriz[][] = new int[filas][columnas];

        for (int i = 0; filas < matriz.length; i--) {

            for (int j = 0; columnas < matriz.length; i--) {
               matriz[filas][columnas]=impares;
               impares -=2;

            }
        }
    }
}
