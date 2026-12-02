package Ejsstringjava;

import java.util.Scanner;

public class Ej3stringjava {
    public static void main(String[] args) {
        Scanner teclado =new Scanner(System.in);
        System.out.println("introduce una frase");
        String frase = teclado.nextLine();
        System.out.println("introduce una palabra");
        String palabra = teclado.nextLine();

        if (frase.contains(palabra)){
            System.out.println("Sí, empieza en la posición "+frase.indexOf(palabra));
        }else {

            System.out.println("No está");
        }
    }
}
