package Ejwhile.Ej9while;

import java.util.Scanner;

public class Ej9while {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String secreta = "código";
        String palabra = " ";
        int intentos = 0;
        boolean bandera = false;
        do {

            System.out.println("introduce una palabra secreta");
            palabra = teclado.nextLine();
            intentos = intentos + 1;

        if (palabra.equals(secreta)){
            bandera=true;
        }
        }while (intentos<3 && bandera==false);


            if(bandera==true){
            System.out.println("Has acertado la palabra");
     } else {
            System.out.println("Se te han agotado el número de vidas");

        }
    }
}
