import java.util.Scanner;

public class AprobadoReprobado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double NOTA_MINIMA = 30;
        
        System.out.print("Ingrese la calificación: ");
        double nota = scanner.nextDouble();
        
        if (nota >= NOTA_MINIMA) {
            System.out.println("APROBADO");
        } else {
            System.out.println("REPROBADO");
        }
        
        scanner.close();
    }
}