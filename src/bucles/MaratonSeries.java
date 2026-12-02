package bucles;

import java.util.Scanner;

public class MaratonSeries {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int minutosTotales = 0;

        System.out.println("Introduce duracion del episodio en minutos (0 -1 para terminar)");
        int duracion = teclado.nextInt();

        while (duracion != -1){
            minutosTotales = minutosTotales + duracion;

            System.out.println("Introduce duracion del siguiente episodio (-1 para terminar): ");
            duracion = teclado.nextInt();
        }

        System.out.println("Maraton finalizado. Tiempo total acumulado: "+ minutosTotales + "minutos.");
    }
}
