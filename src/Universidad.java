
public class Universidad 
{
    
    private String nombre;

    private String direccion ;
    private Estudiante[] estudiantes;

    //estudiantes que es un listado de objetos de tipo Estudiante.

    public Universidad(String nombre, String direccion, Estudiante[] estudiantes) 
   {
        this.nombre = nombre;
        this.direccion = direccion;
        this.estudiantes = estudiantes;
     }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la universidad no puede estar vacío.");
        }
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        if (direccion == null || direccion.trim().isEmpty()) {
            throw new IllegalArgumentException("La dirección no puede estar vacía.");
        }
        this.direccion = direccion;
    }

    public Estudiante[] getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(Estudiante[] estudiantes) {
        this.estudiantes = estudiantes;
    }

 }
 
