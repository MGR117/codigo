package ejs10javarep.Ej2java;

import java.util.Scanner;

public class Ej2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Introduce 6 nombres");
        String nombre=sc.nextLine();
        boolean buscar=false;

        String[] nombres=nombre.split(",");
        System.out.print("Introduce el nombre que quieras buscar");
        String busqueda=sc.nextLine();

        for(int i=0;i<6;i++){
            if(busqueda.equalsIgnoreCase(nombres[i])){
                buscar=true;
                System.out.println(i);

            }
            else {
                System.out.println("nombre no encontrado");
            }

        }
    }
}
