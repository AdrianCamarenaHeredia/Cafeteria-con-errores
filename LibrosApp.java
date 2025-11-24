
package librosapp;
import java.time.LocalDate;
import java.util.Scanner;

/**
 * Clase principal para probar el sistema de biblioteca
 */
public class LibrosApp {
    public static void main(String[] args) {
        Sistema sistema = new Sistema();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== SISTEMA DE GESTION DE BIBLIOTECA UNIVERSITARIA ===\n");
        
        // Ejemplo de uso con manejo de excepciones
        try {
            // Registrar algunos libros
            sistema.registrarLibro("1234567890", "Cien anos de soledad", "Gabriel Garcia Marquez", 3);
            sistema.registrarLibro("0987654321", "El principito", "Antoine de Saint-Exupery", 2);
            sistema.registrarLibro("1122334455", "1984", "George Orwell", 1);
            
            // Registrar algunos usuarios
            sistema.registrarUsuario("U001", "Juan Perez", "Ingenieria en Sistemas", 5);
            sistema.registrarUsuario("U002", "Maria Garcia", "Administración", 3);
            sistema.registrarUsuario("U003", "Carlos Lopez", "Derecho", 7);
            
            // Realizar algunos préstamos
            sistema.realizarPrestamo("U001", "1234567890", LocalDate.now());
            sistema.realizarPrestamo("U002", "0987654321", LocalDate.now());
            
            // Mostrar reporte
            sistema.mostrarReporte();
            
            // Probar manejo de excepciones
            System.out.println("\n--- PRUEBAS DE EXCEPCIONES ---");
            
            // Intentar préstamo con usuario inexistente
            try {
                sistema.realizarPrestamo("U999", "1234567890", LocalDate.now());
            } catch (NullPointerException e) {
                System.err.println("Excepcion manejada: " + e.getMessage());
            }
            
            // Intentar préstamo con libro inexistente
            try {
                sistema.realizarPrestamo("U001", "9999999999", LocalDate.now());
            } catch (LibroNotFoundException e) {
                System.err.println("Excepcion manejada: " + e.getMessage());
            }
            
            // Probar NumberFormatException
            try {
                String entrada = "abc";
                int numero = Integer.parseInt(entrada); // Esto lanzará NumberFormatException
            } catch (NumberFormatException e) {
                System.err.println("NumberFormatException manejada: No se puede convertir 'abc' a numero");
            }
            
            // Probar IllegalArgumentException
            try {
                sistema.registrarLibro("", "Libro sin titulo", "Autor", 1);
            } catch (IllegalArgumentException e) {
                System.err.println("IllegalArgumentException manejada: " + e.getMessage());
            }
            
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
            e.printStackTrace();
        } finally {
            System.out.println("\n=== EJECUCION FINALIZADA ===");
            scanner.close();
        }
    }
}