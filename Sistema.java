
package librosapp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Sistema principal de gestión de préstamos de la biblioteca universitaria
 */
public class Sistema {
    private Map<String, Libro> libros;
    private Map<String, Usuario> usuarios;
    private List<Prestamo> prestamos;
    
    /**
     * Constructor del sistema de biblioteca
     */
    public Sistema() {
        libros = new HashMap<>();
        usuarios = new HashMap<>();
        prestamos = new ArrayList<>();
    }
    
    /**
     * Registra un nuevo libro en el sistema
     * @param isbn ISBN del libro
     * @param titulo Título del libro
     * @param autor Autor del libro
     * @param copiasDisponibles Número de copias disponibles
     * @return true si se registró correctamente, false si ya existe
     * @throws IllegalArgumentException cuando los datos son inválidos
     */
    public boolean registrarLibro(String isbn, String titulo, String autor, int copiasDisponibles) 
            throws IllegalArgumentException {
        
        try {
            if (libros.containsKey(isbn)) {
                System.out.println("El libro con ISBN " + isbn + " ya está registrado.");
                return false;
            }
            
            Libro libro = new Libro(isbn, titulo, autor, copiasDisponibles);
            libros.put(isbn, libro);
            System.out.println("Libro registrado exitosamente: " + titulo);
            return true;
            
        } catch (IllegalArgumentException e) {
            System.err.println("Error al registrar libro: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Registra un nuevo usuario en el sistema
     * @param claveUsuario Clave única del usuario
     * @param nombre Nombre del usuario
     * @param licenciatura Licenciatura que estudia
     * @param semestre Semestre que cursa
     * @return true si se registró correctamente, false si ya existe
     * @throws IllegalArgumentException cuando los datos son inválidos
     */
    public boolean registrarUsuario(String claveUsuario, String nombre, String licenciatura, int semestre) 
            throws IllegalArgumentException {
        
        try {
            if (usuarios.containsKey(claveUsuario)) {
                System.out.println("El usuario con clave " + claveUsuario + " ya esta registrado.");
                return false;
            }
            
            Usuario usuario = new Usuario(claveUsuario, nombre, licenciatura, semestre);
            usuarios.put(claveUsuario, usuario);
            System.out.println("Usuario registrado exitosamente: " + nombre);
            return true;
            
        } catch (IllegalArgumentException e) {
            System.err.println("Error al registrar usuario: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Realiza un préstamo de libro
     * @param claveUsuario Clave del usuario que solicita el préstamo
     * @param isbn ISBN del libro a prestar
     * @param fechaPrestamo Fecha del préstamo
     * @return true si el préstamo fue exitoso, false en caso contrario
     * @throws LibroNotFoundException cuando el libro no existe o no hay copias
     * @throws NullPointerException cuando el usuario no existe
     */
    public boolean realizarPrestamo(String claveUsuario, String isbn, LocalDate fechaPrestamo) 
            throws LibroNotFoundException, NullPointerException {
        
        // Validaciones iniciales
        if (claveUsuario == null || claveUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("La clave de usuario no puede ser nula o vacia");
        }
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("El ISBN no puede ser nulo o vacio");
        }
        
        try {
            // Buscar usuario
            Usuario usuario = usuarios.get(claveUsuario);
            if (usuario == null) {
                throw new NullPointerException("Usuario no encontrado con clave: " + claveUsuario);
            }
            
            // Buscar libro
            Libro libro = libros.get(isbn);
            if (libro == null) {
                throw new LibroNotFoundException("Libro no encontrado con ISBN: " + isbn);
            }
            
            // Verificar copias disponibles
            if (libro.getCopiasDisponibles() <= 0) {
                throw new LibroNotFoundException("No hay copias disponibles del libro: " + libro.getTitulo());
            }
            
            // Realizar préstamo
            libro.prestarLibro();
            Prestamo prestamo = new Prestamo(usuario, libro, fechaPrestamo);
            prestamos.add(prestamo);
            
            System.out.println("Prestamo realizado exitosamente:");
            System.out.println("Usuario: " + usuario.getNombre());
            System.out.println("Libro: " + libro.getTitulo());
            System.out.println("Fecha: " + fechaPrestamo);
            
            return true;
            
        } catch (NullPointerException | LibroNotFoundException e) {
            System.err.println("Error en prestamo: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Muestra un reporte de libros disponibles y prestados
     */
    public void mostrarReporte() {
        System.out.println("\n=== REPORTE DE BIBLIOTECA ===");
        
        // Libros disponibles
        System.out.println("\n--- LIBROS DISPONIBLES ---");
        boolean hayDisponibles = false;
        for (Libro libro : libros.values()) {
            if (libro.getCopiasDisponibles() > 0) {
                System.out.println(libro);
                hayDisponibles = true;
            }
        }
        if (!hayDisponibles) {
            System.out.println("No hay libros disponibles en este momento.");
        }
        
        // Libros prestados
        System.out.println("\n--- LIBROS PRESTADOS ---");
        boolean hayPrestamos = false;
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getFechaDevolucion() == null) {
                System.out.println(prestamo);
                hayPrestamos = true;
            }
        }
        if (!hayPrestamos) {
            System.out.println("No hay libros prestados en este momento.");
        }
        
        // Estadísticas
        System.out.println("\n--- ESTADISTICAS ---");
        System.out.println("Total de libros registrados: " + libros.size());
        System.out.println("Total de usuarios registrados: " + usuarios.size());
        System.out.println("Total de prestamos activos: " + prestamos.stream()
                .filter(p -> p.getFechaDevolucion() == null).count());
    }
    
    /**
     * Busca un libro por ISBN
     * @param isbn ISBN del libro a buscar
     * @return El libro encontrado
     * @throws LibroNotFoundException cuando el libro no existe
     */
    public Libro buscarLibroPorISBN(String isbn) throws LibroNotFoundException {
        Libro libro = libros.get(isbn);
        if (libro == null) {
            throw new LibroNotFoundException("Libro no encontrado con ISBN: " + isbn);
        }
        return libro;
    }
    
    /**
     * Busca un usuario por clave
     * @param claveUsuario Clave del usuario a buscar
     * @return El usuario encontrado
     * @throws NullPointerException cuando el usuario no existe
     */
    public Usuario buscarUsuarioPorClave(String claveUsuario) throws NullPointerException {
        Usuario usuario = usuarios.get(claveUsuario);
        if (usuario == null) {
            throw new NullPointerException("Usuario no encontrado con clave: " + claveUsuario);
        }
        return usuario;
    }
    
    // Getters para acceso a las colecciones
    public Map<String, Libro> getLibros() {
        return new HashMap<>(libros);
    }
    
    public Map<String, Usuario> getUsuarios() {
        return new HashMap<>(usuarios);
    }
    
    public List<Prestamo> getPrestamos() {
        return new ArrayList<>(prestamos);
    }
}