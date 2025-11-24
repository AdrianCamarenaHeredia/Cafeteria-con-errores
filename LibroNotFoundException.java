
package librosapp;
/**
 * Excepción personalizada para cuando un libro no se encuentra en el sistema
 * o no hay copias disponibles
 */
public class LibroNotFoundException extends Exception {
    
    /**
     * Constructor de la excepción con mensaje personalizado
     * @param message Mensaje descriptivo del error
     */
    public LibroNotFoundException(String message) {
        super(message);
    }
    
    /**
     * Constructor de la excepción con mensaje y causa
     * @param message Mensaje descriptivo del error
     * @param cause Excepción que causó este error
     */
    public LibroNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
