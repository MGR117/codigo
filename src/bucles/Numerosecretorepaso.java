package bucles;

import java.util.Scanner;

public class Numerosecretorepaso {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Scanner kb = new Scanner(System.in);



        System.out.println("Tienes 3 intentos");


        int vidas = 3;
        int numeroSecreto = 26;
        while ( vidas > 0) {
            System.out.println("Adivina el número secreto: (0-50)");
            int numeroUsuario = kb.nextInt();
            if(numeroUsuario == numeroSecreto){
                System.out.println("has adivinado el número secreto");
                break;
            }else {
                System.out.println("Fallaste el número secreto");
                vidas--;
                System.out.println("Te quedan " + vidas + "vidas");

                if(vidas==0){
                    System.out.println("Has agotado el número de vidas, has perdido");
                }else{
                    System.out.println("Te quedan "+ vidas +"vidas");
                }
            }
        }
    }
}

