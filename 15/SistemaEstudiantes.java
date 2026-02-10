import java.util.Scanner;

public class SistemaEstudiantes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Sistema de Estudiantes ===");
        
        System.out.print("Ingrese nombre del estudiante: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Ingrese curso matriculado: ");
        String curso = scanner.nextLine();
        
        // Crear Estudiante
        Estudiante estudiante = new Estudiante(nombre, curso);
        
        // calificaciones
        estudiante.ingresarCalificaciones();
        
        // Mostrar 
        estudiante.mostrarInformacion();
        
        scanner.close();
    }
}