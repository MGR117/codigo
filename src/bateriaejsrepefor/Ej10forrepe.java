package bateriaejsrepefor;

import java.util.Scanner;

public class Ej10forrepe {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("introduce el numero");
        int num = teclado.nextInt();

        for (int i=1; i< 10;i++){

            System.out.println("el numero introducido es "+num+"*"+i+"el resultado es: "+(num*i));

        }
    }
}
