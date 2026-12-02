package bateriafor;

public class Ej3bateriafor {
    public static void main(String[] args) {


    int[][] matriz = new int[5][5];
    int numero = 49;

    // Rellenar la matriz con números impares de mayor a menor
        for (int i = 0; i < matriz.length; i++) {
        for (int j = 0; j < matriz[i].length; j++) {
            matriz[i][j] = numero;
            numero -= 2;
        }
    }

    // Mostrar la matriz
        System.out.println("Matriz de números impares:");

        for (int i = 0; i < matriz.length; i++) {
        for (int j = 0; j < matriz[i].length; j++) {
            System.out.print(matriz[i][j] + "\t");
        }
        System.out.println();
    }
}
}
