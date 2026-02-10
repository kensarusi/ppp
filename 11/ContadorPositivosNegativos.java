import java.util.Scanner;

public class ContadorPositivosNegativos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int positivos = 0;
        int negativos = 0;
        int numero;
        
        System.out.println("Ingrese números (0 para terminar):");
        
        do {
            System.out.print("Número: ");
            numero = scanner.nextInt();
            
            if (numero > 0) {
                positivos++;
            } else if (numero < 0) {
                negativos++;
            }
            
        } while (numero != 0);
        
        System.out.println("Números positivos: " + positivos);
        System.out.println("Números negativos: " + negativos);
        
        scanner.close();
    }
}