import java.util.Scanner;

public class DescuentoCompra {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double LIMITE_DESCUENTO = 100;
        final double PORCENTAJE_DESCUENTO = 0.10;
        
        System.out.print("Ingrese monto de la compra: ");
        double monto = scanner.nextDouble();
        
        double total = monto;
        
        if (monto > LIMITE_DESCUENTO) {
            double descuento = monto * PORCENTAJE_DESCUENTO;
            total = monto - descuento;
            System.out.printf("Descuento aplicado: $%.2f%n", descuento);
        }
        
        System.out.printf("Total a pagar: $%.2f%n", total);
        
        scanner.close();
    }
}