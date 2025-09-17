// Librerías
import Hilos.Hilos;
import java.util.Scanner;

// Clase principal
public class Main {
    // Método main
    public static void main(String[] args) {
        // Scanner para leer entrada del usuario
        Scanner sc = new Scanner(System.in);

        // Preguntar al usuario cuántos hilos desea crear
        System.out.println("¿Cuántos hilos deseas crear?");
        int cantidad = sc.nextInt();

        // Crear un arreglo para almacenar los hilos
        Hilos[] hilos = new Hilos[cantidad];

        // Primero recolectamos todos los datos
        for (int i = 0; i < cantidad; i++) {
            System.out.println("Hilo " + (i + 1) + " - Ingresa n1:");
            int n1 = sc.nextInt();
            System.out.println("Hilo " + (i + 1) + " - Ingresa n2:");
            int n2 = sc.nextInt();

            // Crear un nuevo hilo y asignarlo al arreglo
            hilos[i] = new Hilos(n1, n2, "Hilo " + (i + 1));
        }

        // Luego iniciamos todos los hilos
        for (Hilos hilo : hilos) {
            // Iniciar el hilo
            hilo.start();
        }

        // Cerrar el scanner
        sc.close();
    }
}
