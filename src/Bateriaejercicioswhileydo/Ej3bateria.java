package Bateriaejercicioswhileydo;

import java.util.Scanner;

public class Ej3bateria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int num1 = 0;
        int num2 = 0;
        int num3 = 0;
        int num4 = 0;
        int num5 = 0;
        int num6 = 0;
        int num7 = 0;
        int num8 = 0;
        int num9 = 0;
        int num10 = 0;
         int suma = 0;
         int i =0;

        do {
            System.out.println("introduce el primer número");
             num1 = teclado.nextInt();

            System.out.println("introduce el segundo número");
            num2 = teclado.nextInt();

            System.out.println("introduce el tercer número");
            num3 = teclado.nextInt();

            System.out.println("introduce el cuarto número");
            num4 = teclado.nextInt();

            System.out.println("introduce el quinto número");
            num5 = teclado.nextInt();

            System.out.println("introduce el sexto número");
            num6 = teclado.nextInt();

            System.out.println("introduce el septimo número");
            num7 = teclado.nextInt();

            System.out.println("introduce el octavo número");
            num8 = teclado.nextInt();

            System.out.println("introduce el noveno número");
            num9 = teclado.nextInt();

            System.out.println("introduce el decimo número");
            num10 = teclado.nextInt();
        }

        while (i == 10);{
       suma= num1+num2+num3+num4+num5+num6+num7+num8+num9+num10;
            System.out.println("la suma de todo da "+suma);
        }
    }
}
