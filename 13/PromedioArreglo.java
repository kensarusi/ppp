import java.util.Scanner;

public class PromedioArreglo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int TAMANO = 10;
        double[] numeros = new double[TAMANO];
        
        System.out.println("Ingrese 10 números:");
        
        for (int i = 0; i < TAMANO; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextDouble();
        }
        
        double suma = 0;
        double mayor = numeros[0];
        double menor = numeros[0];
        
        for (int i = 0; i < TAMANO; i++) {
            suma += numeros[i];
            
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
            
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }
        
        double promedio = suma / TAMANO;
        
        System.out.printf("Promedio: %.2f%n", promedio);
        System.out.printf("Número mayor: %.2f%n", mayor);
        System.out.printf("Número menor: %.2f%n", menor);
        
        scanner.close();
    }
}