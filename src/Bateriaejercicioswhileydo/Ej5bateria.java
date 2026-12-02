package Bateriaejercicioswhileydo;

public class Ej5bateria {
    public static void main(String[] args) {

        int[] numeros = {11, 9, 7, 5, 3, 1};
        int[] invertido = new int[6];

        for (int i = 0; i < numeros.length; i++) {
            invertido[i] = numeros[numeros.length - 1 - i];
        }

        System.out.println("Array original:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        System.out.println("\nArray invertido:");
        for (int i = 0; i < invertido.length; i++) {
            System.out.print(invertido[i] + " ");
        }
    }
}

