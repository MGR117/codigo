package ejs10javarep.Ej4java;

import java.util.Scanner;

public class Ej4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("introduce 7 palabras");
        String palabra = sc.nextLine();

        String[] array = palabra.split(",");



        int longitud = 0;
         int posicion = 0;
        String mayor = " ";

       for (int i=0; i<7; i++){
           if (array[i].length()>longitud) {
               longitud = array[i].length();
               mayor = array[i];
               posicion = i;
           }

       }
        System.out.print(mayor);

        System.out.print( "posicion "+posicion);
        System.out.println("longitud "+longitud);
    }
}
