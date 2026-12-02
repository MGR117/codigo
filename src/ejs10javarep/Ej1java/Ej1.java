package ejs10javarep.Ej1java;

import java.util.Scanner;

public class Ej1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*String[] nombres = new String[5];*/

        System.out.println("Introduce 5 nombres");
        String nombre = sc.nextLine();
        String[] nombres = nombre.split(",");


           /* System.out.println("Introduce  nombre");
            String nombre = sc.nextLine();

        String mayuscula=nombre.toUpperCase();
        int longitud=nombre.length();




for (int i=0;i<array.length;i++){
    array[i]=nombre;
    System.out.println("introduce nombre");
    nombre=sc.nextLine();
    }*/
        for (int j=0;j<nombres.length;j++){

            System.out.print(","+ nombres[j].toUpperCase()+"(" +nombres[j].length()+")");

        }





    }
}
