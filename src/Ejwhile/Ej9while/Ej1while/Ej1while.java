package Ejwhile.Ej9while.Ej1while;



import java.util.Scanner;


public class Ej1while {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int cuenta = 10;

        while(cuenta>0) {
            System.out.println(cuenta);
            cuenta--;
            System.out.println(cuenta);
            cuenta--;
            System.out.println(cuenta);
            cuenta--;
            System.out.println(cuenta);
            cuenta--;
            System.out.println(cuenta);
            cuenta--;
        }
        System.out.println("Despegue");
    }
}
