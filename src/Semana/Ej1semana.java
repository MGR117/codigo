package Semana;

import java.util.Scanner;

public class Ej1semana {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce un numero entero");
        int num = teclado.nextInt();

        if(num==1 && num>0){
            System.out.println("es lunes");
        }
        if(num==2 && num>0){
            System.out.println("es martes");
        }
        if(num==3 && num>0){
            System.out.println("es miercoles");
        }
        if(num==4 && num>0){
            System.out.println("es jueves");
        }
        if(num==5 && num>0){
            System.out.println("es viernes");
        }
        if (num==6 && num>0){
            System.out.println("es sabado");
        }
        if (num==7 && num>0){
            System.out.println("es domingo");
        }
        else {
            System.out.println("numero erroneo");

        }
    }
}
