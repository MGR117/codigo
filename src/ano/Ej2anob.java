package ano;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Scanner;

public class Ej2anob {
    public static <LocalDay> void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("introduce el número del anho");
        int anho = teclado.nextInt();

        LocalDate fecha = LocalDate.of(anho,7,25);

        if (fecha.getDayOfWeek() == DayOfWeek.SUNDAY) {
            System.out.println("El año " + anho + " es Xacobeo.");
        } else {
            System.out.println("El año " + anho + " NO es Xacobeo.");
        }

    }
}
