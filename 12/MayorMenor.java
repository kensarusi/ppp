import java.util.Scanner;

public class MayorMenor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Ingrese números (-1 para terminar):");
        
        int numero;
        int mayor = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        
        do {
            System.out.print("Número: ");
            numero = scanner.nextInt();
            
            if (numero != -1) {
                if (numero > mayor) {
                    mayor = numero;
                }
                if (numero < menor) {
                    menor = numero;
                }
            }
            
        } while (numero != -1);
        
        if (mayor == Integer.MIN_VALUE) {
            System.out.println("No se ingresaron números");
        } else {
            System.out.println("Número mayor: " + mayor);
            System.out.println("Número menor: " + menor);
        }
        
        scanner.close();
    }
}