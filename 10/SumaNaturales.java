import java.util.Scanner;

public class SumaNaturales {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese N (número natural): ");
        int N = scanner.nextInt();
        
        int suma = 0;
        
        for (int i = 1; i <= N; i++) {
            suma += i;
        }
        
        System.out.println("La suma de los primeros " + N + " números naturales es: " + suma);
        
        scanner.close();
    }
}