import java.util.Scanner;

class Estudiante {
    // Atributos
    private String nombre;
    private String curso;
    private double[] calificaciones;
    
    // Constru
    public Estudiante(String nombre, String curso) {
        this.nombre = nombre;
        this.curso = curso;
        this.calificaciones = new double[3];
    }
    
    // Método para ingresar calificaciones
    public void ingresarCalificaciones() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese las 3 calificaciones para " + nombre + ":");
        
        for (int i = 0; i < 3; i++) {
            System.out.print("Calificación " + (i + 1) + ": ");
            calificaciones[i] = scanner.nextDouble();
        }
    }
    
    // Método para calcular promedio
    public double calcularPromedio() {
        double suma = 0;
        for (double calificacion : calificaciones) {
            suma += calificacion;
        }
        return suma / 3;
    }
    
    // Método para determinar si aprueba
    public boolean aprueba() {
        return calcularPromedio() >= 60;
    }
    
    // Método para mostrar información
    public void mostrarInformacion() {
        System.out.println("\n=== Información del Estudiante ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Curso: " + curso);
        System.out.printf("Promedio: %.2f%n", calcularPromedio());
        
        if (aprueba()) {
            System.out.println("Estado: APROBADO");
        } else {
            System.out.println("Estado: REPROBADO");
        }
    }
}
