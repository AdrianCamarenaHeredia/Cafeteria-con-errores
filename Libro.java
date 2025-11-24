
package librosapp;
import java.util.Objects;

/**
 * Clase que representa un libro en la biblioteca
 */
public class Libro {
    private String isbn;
    private String titulo;
    private String autor;
    private int copiasDisponibles;
    
    /**
     * Constructor de la clase Libro
     * @param isbn ISBN del libro
     * @param titulo Título del libro
     * @param autor Autor del libro
     * @param copiasDisponibles Número de copias disponibles
     * @throws IllegalArgumentException cuando los datos son inválidos
     */
    public Libro(String isbn, String titulo, String autor, int copiasDisponibles) 
            throws IllegalArgumentException {
        
        // Validaciones con aserciones para depuración
        assert isbn != null && !isbn.trim().isEmpty() : "ISBN no puede ser nulo o vacio";
        assert titulo != null && !titulo.trim().isEmpty() : "Titulo no puede ser nulo o vacio";
        
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("El ISBN no puede ser nulo o vacio");
        }
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede ser nulo o vacio");
        }
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("El autor no puede ser nulo o vacio");
        }
        if (copiasDisponibles < 0) {
            throw new IllegalArgumentException("Las copias disponibles no pueden ser negativas");
        }
        
        this.isbn = isbn.trim();
        this.titulo = titulo.trim();
        this.autor = autor.trim();
        this.copiasDisponibles = copiasDisponibles;
    }
    
    // Getters y Setters
    public String    getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("El ISBN no puede ser nulo o vacio");
        }
        this.isbn = isbn.trim();
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede ser nulo o vacio");
        }
        this.titulo = titulo.trim();
    }
    
    public String getAutor() {
        return autor;
    }
    
    public void setAutor(String autor) {
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("El autor no puede ser nulo o vacio");
        }
        this.autor = autor.trim();
    }
    
    public int getCopiasDisponibles() {
        return copiasDisponibles;
    }
    
    public void setCopiasDisponibles(int copiasDisponibles) {
        if (copiasDisponibles < 0) {
            throw new IllegalArgumentException("Las copias disponibles no pueden ser negativas");
        }
        this.copiasDisponibles = copiasDisponibles;
    }
    
    /**
     * Método para prestar una copia del libro
     * @throws LibroNotFoundException cuando no hay copias disponibles
     */
    public void prestarLibro() throws LibroNotFoundException {
        if (copiasDisponibles <= 0) {
            throw new LibroNotFoundException("No hay copias disponibles del libro: " + titulo);
        }
        copiasDisponibles--;
    }
    
    /**
     * Método para devolver una copia del libro
     */
    public void devolverLibro() {
        copiasDisponibles++;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Libro libro = (Libro) obj;
        return Objects.equals(isbn, libro.isbn);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
    
    @Override
    public String toString() {
        return String.format("ISBN: %s, Titulo: %s, Autor: %s, Copias Disponibles: %d", 
                isbn, titulo, autor, copiasDisponibles);
    }
}