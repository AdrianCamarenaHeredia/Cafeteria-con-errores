
package librosapp;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Clase que representa un préstamo de libro
 */
public class Prestamo {
    private Usuario usuario;
    private Libro libro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    
    /**
     * Constructor de la clase Prestamo
     * @param usuario Usuario que realiza el préstamo
     * @param libro Libro que se presta
     * @param fechaPrestamo Fecha en que se realiza el préstamo
     * @throws NullPointerException cuando usuario o libro son nulos
     */
    public Prestamo(Usuario usuario, Libro libro, LocalDate fechaPrestamo) 
            throws NullPointerException {
        
        if (usuario == null) {
            throw new NullPointerException("El usuario no puede ser nulo");
        }
        if (libro == null) {
            throw new NullPointerException("El libro no puede ser nulo");
        }
        if (fechaPrestamo == null) {
            throw new NullPointerException("La fecha de prestamo no puede ser nula");
        }
        
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = null;
    }
    
    // Getters y Setters
    public Usuario getUsuario() {
        return usuario;
    }
    
    public Libro getLibro() {
        return libro;
    }
    
    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }
    
    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }
    
    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }
    
    /**
     * Método para registrar la devolución del libro
     */
    public void devolverLibro() {
        this.fechaDevolucion = LocalDate.now();
        libro.devolverLibro();
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String fechaDev = (fechaDevolucion != null) ? 
                fechaDevolucion.format(formatter) : "Pendiente";
        
        return String.format("Usuario: %s, Libro: %s, Fecha Prestamo: %s, Fecha Devolucion: %s", 
                usuario.getNombre(), libro.getTitulo(), 
                fechaPrestamo.format(formatter), fechaDev);
    }
}