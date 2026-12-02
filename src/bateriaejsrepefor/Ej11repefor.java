package bateriaejsrepefor;

import java.util.Scanner;

public class Ej11repefor {
    public static void main(String[] args) {
        Scanner teclado =new Scanner(System.in);

int num;
int numeronegativo = 0;
         for (int i=1; i<=10;i++){
             System.out.println("introduce el numero");
             num = teclado.nextInt();
num++;

             if (num>0){
                 System.out.println("esto es un numero positivo"+num);

             }
             else {
                 System.out.println("esto es un numero negativo"+num);

             }
         }
    }
}
