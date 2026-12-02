package Reto.Bloque1;

import java.util.Scanner;

public class Ej12bloque {
    public static void main(String[] args) {
        Scanner teclado= new Scanner(System.in);
        System.out.println("introduce el número");
        int num= teclado.nextInt();
         num=0;
         int pasos= 0;
         int producto=1;
         int temp= Math.abs(num);
        if(temp==0){
            producto=0;
        }
        while (temp>0){

            int digito= temp%10;
            producto=digito*producto;
            temp /= 10;
        pasos= pasos+1;

        }

        System.out.println("el resultado de los números multiplicados entre sí es "+producto);
    }
}
