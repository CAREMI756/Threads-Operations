package Hilos;

// Librerías
import java.util.Random;

// Clase Hilos que extiende de Thread
public class Hilos extends Thread{
    // Atributos
    private int n1, n2;

    // Constructor
    public Hilos(int n1, int n2, String nombre) {
        this.n1 = n1;
        this.n2 = n2;
        this.setName(nombre); // Asignar nombre personalizado
    }

    // Método run

    @Override
    public void run() {
        // Llamada al método operacion
        operacion();
    }

    // Método operacion
    public void operacion() {
        // Generar un número aleatorio entre 1 y 1000
        Random rand = new Random();
        int n = rand.nextInt(1000) + 1; // Número aleatorio entre 1 y 1000
        int suma = 0; // Variable para almacenar la suma

        // Sumar los números del n1 a n2
        for(int i = n1; i <= n2; i++) {
            suma += i;
        }

        // Imprimir el resultado
        System.out.println(getName() + " suma total: " + suma + " (con n = " + n + ")");
    }
}
