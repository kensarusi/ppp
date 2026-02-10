import java.util.Scanner;

public class SalarioSemanal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese horas trabajadas en la semana: ");
        double horas = scanner.nextDouble();
        
        System.out.print("Ingrese pago por hora: ");
        double pagoHora = scanner.nextDouble();
        
        double salario = horas * pagoHora;
        
        System.out.printf("El salario semanal es: $%.2f%n", salario);
        
        scanner.close();
    }
}