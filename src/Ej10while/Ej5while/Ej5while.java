package Ej10while.Ej5while;


import java.util.Scanner;

public class Ej5while {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);


        int num = 1;
        int suma = 0;
        while(suma<100){
            suma =suma +num;
            num = num +1;
        }
        num=num-1;
        System.out.println("la suma es "+suma+ "el número hasta que se sumo es "+num);







    }
}
