
package librosapp;
import java.util.Objects;

/**
 * Clase que representa un usuario de la biblioteca
 */
public class Usuario {
    private String claveUsuario;
    private String nombre;
    private String licenciatura;
    private int semestre;
    
    /**
     * Constructor de la clase Usuario
     * @param claveUsuario Clave única del usuario
     * @param nombre Nombre del usuario
     * @param licenciatura Licenciatura que estudia
     * @param semestre Semestre que cursa
     * @throws IllegalArgumentException cuando los datos son inválidos
     */
    public Usuario(String claveUsuario, String nombre, String licenciatura, int semestre) 
            throws IllegalArgumentException {
        
        // Aserción para depuración
        assert claveUsuario != null && !claveUsuario.trim().isEmpty() : "Clave de usuario no puede ser nula o vacia";
        
        if (claveUsuario == null || claveUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("La clave de usuario no puede ser nula o vacia");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacio");
        }
        if (licenciatura == null || licenciatura.trim().isEmpty()) {
            throw new IllegalArgumentException("La licenciatura no puede ser nula o vacia");
        }
        if (semestre < 1 || semestre > 12) {
            throw new IllegalArgumentException("El semestre debe estar entre 1 y 12");
        }
        
        this.claveUsuario = claveUsuario.trim();
        this.nombre = nombre.trim();
        this.licenciatura = licenciatura.trim();
        this.semestre = semestre;
    }
    
    // Getters y Setters
    public String getClaveUsuario() {
        return claveUsuario;
    }
    
    public void setClaveUsuario(String claveUsuario) {
        if (claveUsuario == null || claveUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("La clave de usuario no puede ser nula o vacia");
        }
        this.claveUsuario = claveUsuario.trim();
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacio");
        }
        this.nombre = nombre.trim();
    }
    
    public String getLicenciatura() {
        return licenciatura;
    }
    
    public void setLicenciatura(String licenciatura) {
        if (licenciatura == null || licenciatura.trim().isEmpty()) {
            throw new IllegalArgumentException("La licenciatura no puede ser nula o vacia");
        }
        this.licenciatura = licenciatura.trim();
    }
    
    public int getSemestre() {
        return semestre;
    }
    
    public void setSemestre(int semestre) {
        if (semestre < 1 || semestre > 12) {
            throw new IllegalArgumentException("El semestre debe estar entre 1 y 12");
        }
        this.semestre = semestre;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Usuario usuario = (Usuario) obj;
        return Objects.equals(claveUsuario, usuario.claveUsuario);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(claveUsuario);
    }
    
    @Override
    public String toString() {
        return String.format("Clave: %s, Nombre: %s, Licenciatura: %s, Semestre: %d", 
                claveUsuario, nombre, licenciatura, semestre);
    }
}