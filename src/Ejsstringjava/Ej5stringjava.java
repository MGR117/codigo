package Ejsstringjava;

import java.util.Scanner;

public class Ej5stringjava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese correo:");
        String correo = sc.nextLine();

        int posicion = correo.indexOf("@");

        System.out.println(correo.substring(0,posicion));
        System.out.println(correo.substring(posicion+1));
    }
}
