package Ejsstringjava;

import java.util.Scanner;

public class Ej4stringjava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String secreta = "Java";

        System.out.println("introduce la clave");
        String palabra = sc.nextLine();

if (palabra.equals(secreta)){
    System.out.println("Exacta");
}
else  if (palabra.equalsIgnoreCase(secreta)){
    System.out.println("Casi");
}
else {
    System.out.println("Incorrecta");
}

    }
}
