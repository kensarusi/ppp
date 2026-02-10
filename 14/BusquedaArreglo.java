import java.util.Scanner;
import java.util.Random;

public class BusquedaArreglo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        final int TAMANO = 10;
        int[] numeros = new int[TAMANO];
        
        // Generar arreglo automáticamente
        System.out.print("Arreglo generado: ");
        for (int i = 0; i < TAMANO; i++) {
            numeros[i] = random.nextInt(100); // Números entre 0 y 99
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
        
        System.out.print("Ingrese valor a buscar: ");
        int valor = scanner.nextInt();
        
        boolean encontrado = false;
        int posicion = -1;
        
        for (int i = 0; i < TAMANO; i++) {
            if (numeros[i] == valor) {
                encontrado = true;
                posicion = i;
                break;
            }
        }
        
        if (encontrado) {
            System.out.println("El valor " + valor + " existe en el arreglo (posición " + posicion + ")");
        } else {
            System.out.println("El valor " + valor + " NO existe en el arreglo");
        }
        
        scanner.close();
    }
}