package switch_case;

import java.util.Scanner;

public class Selectorplan {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Elige tu plan:");
        String plan = teclado.nextLine();

        switch (plan){
            case "ESTANDAR":
                System.out.println("Plan Estandar: 2 pantallas simultaneas en Full HD.");
                break;
            case "PREMIUM":
                System.out.println("Plan Premium: 4 pantallas simultaneas en 4k Ultra HD.");
                break;

            default:
                System.out.println("Tipo de suscripcion no reconocida.");
                break;
        }
    }
}
