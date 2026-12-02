package ano;

import java.util.Scanner;

public class Ej2anoa {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("introduce el numero del anho");
        int anho = teclado.nextInt();

        if(anho%4==0){
            System.out.println("el anho es bisiesto");
        }else {
            System.out.println("el anho no es bisiesto");
        }

    }
}
