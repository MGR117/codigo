package Ejsstringjava;

import java.util.Scanner;

public class Ej1stringjava {


    public static void main(String[] args) {
        Scanner teclado= new Scanner(System.in);

        System.out.println("introduce la palabra");
       String palabra=teclado.nextLine();


         int tamanho = palabra.length();
        /*System.out.println(palabra.length());*/
        System.out.println(tamanho);
        System.out.println(palabra.charAt(0));
        System.out.println(palabra.charAt(tamanho-1));
        /*
        int tamanho2="Java".charAt(0);
        System.out.println(tamanho2);

        int a = 0;
        int tamanho3="a".length()-1;
        System.out.println("Palabra:"+tamanho3);



*/

    }
}


