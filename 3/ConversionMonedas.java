import java.util.Scanner;

public class ConversionMonedas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double TIPO_CAMBIO = 0.92;
        
        System.out.print("Ingrese cantidad en dólares: ");
        double dolares = scanner.nextDouble();
        
        double euros = dolares * TIPO_CAMBIO;
        
        System.out.printf("%.2f dólares = %.2f euros%n", dolares, euros);
        
        scanner.close();
    }
}