import java.util.Scanner;

public class detectorvariables {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int num1 = 0;
        int num2 = 0;
        int num3 = 0;
        int num4 = 0;
        int num5 = 0;
       int contador = 0;
        int mayor = 0;
        int menor;
        double media;
        int suma = 0;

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

          menor = num1;

            if(num2<menor){
               menor = num2;
            }
            if (num3<menor){
                menor = num3;
            }

            if (num4<menor){
                menor = num4;
            }

            if (num5<menor){
                menor = num5;
            }

            else {
                mayor = num1;

                if (num2>mayor){
                    mayor = num2;
                }
                if (num3>mayor){
                   mayor = num3;
                }
                if (num4>mayor){
                    mayor = num4;
                }
                if (num5>mayor){
                    mayor = num5;
                }


                System.out.println("el número mayor es "+mayor);
                System.out.println("el número menor es "+menor);

                if (num1 % 3 == 0 && num1 % 4 == 0) {
                    suma = suma + num1;
                    contador= contador+1;
                }

                if (num2 % 3 == 0 && num2 % 4 == 0) {
                    suma = suma + num2;
                    contador= contador+1;
                }

                if (num3 % 3 == 0 && num3 % 4 == 0) {
                    suma = suma + num3;
                    contador= contador+1;
                }

                if (num4 % 3 == 0 && num4 % 4 == 0) {
                    suma = suma + num4;
                    contador= contador+1;
                }

                if (num5 % 3 == 0 && num5 % 4 == 0) {
                    suma = suma + num5;
                    contador= contador+1;
                }

                // Calcular la media
                if (contador > 0) {
                    media = (double) suma / contador;

                    System.out.println("La suma de los múltiplos es: " + suma);
                    System.out.println("La media es: " + media);
                } else {
                    System.out.println("No hay números múltiplos de 3 y 4 al mismo tiempo.");
                }
            }
    }







}
