import java.util.Scanner;

public class MenuEjemplo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("=== MENÚ PRINCIPAL ===");
            System.out.println("1 - Registrar usuario");
            System.out.println("2 - Eliminar usuario");
            System.out.println("3 - Añadir review");
            System.out.println("4 - Eliminar review");
            System.out.println("0 - Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.println("Has elegido registrar usuario.");
            } else if (opcion == 2) {
                System.out.println("Has elegido eliminar usuario.");
            } else if (opcion == 3) {
                System.out.println("Has elegido añadir review.");
            } else if (opcion == 4) {
                System.out.println("Has elegido eliminar review.");
            } else if (opcion == 0) {
              System.out.println("¡Hasta pronto!");
            } else {
                System.out.println("Opción no válida. Intenta de nuevo.");
            }
                System.out.println();
            } while (opcion != 0);

            System.out.println("Opción no válida");
    }
}
