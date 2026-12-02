package Ejwhile.Ej9while.ej8while;

import java.util.Scanner;
//Detector de anomalías
public class Ej8while {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int num = 0;
        boolean bandera = false;
        int contador = 0;


        while (contador < 5) {
            System.out.println("introduce un número entero");
            num = teclado.nextInt();
            contador = contador+1;

            if (num <= 0) {
                bandera = true;
            }
        }
            if (bandera == true) {
                System.out.println("se ha metido un número negativo");

            }else{
                System.out.println("No se ha introducido ningún número negativo");
            }
        }
    }





