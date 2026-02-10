import java.util.Scanner;

public class PromedioNotas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese nota 1: ");
        double nota1 = scanner.nextDouble();
        
        System.out.print("Ingrese nota 2: ");
        double nota2 = scanner.nextDouble();
        
        System.out.print("Ingrese nota 3: ");
        double nota3 = scanner.nextDouble();
        
        double promedio = (nota1 + nota2 + nota3) / 3;
        
        System.out.printf("El promedio es: %.2f%n", promedio);
        
        scanner.close();
    }
}