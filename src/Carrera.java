public class Carrera {

    private String nombre;
    private Estudiante[] estudiantes;
    private int cantidadEstudiantes; // para saber cuántos estudiantes hay

    // Constructor
    public Carrera(String nombre, int capacidadMaxima) {
        setNombre(nombre);
        this.estudiantes = new Estudiante[capacidadMaxima];
        this.cantidadEstudiantes = 0;
    }

    // Método para agregar estudiante
    public void agregarEstudiante(Estudiante estudiante) {
        if (cantidadEstudiantes < estudiantes.length) {
            estudiantes[cantidadEstudiantes] = estudiante;
            cantidadEstudiantes++;
        } else {
            System.out.println("No se pueden agregar más estudiantes (capacidad máxima alcanzada).");
        }
    }

    // Método para listar estudiantes y mostrar su promedio
    public void listarEstudiantes() {
        System.out.println("Estudiantes de la carrera " + nombre + ":");
        for (int i = 0; i < cantidadEstudiantes; i++) {
            Estudiante e = estudiantes[i];
            System.out.println(" - " + e.getNombre() + " | Promedio: " + e.calcularPromedio());
        }
    }

    // Método para buscar un estudiante por nombre
    public Estudiante buscarEstudiante(String nombre) {
        for (int i = 0; i < cantidadEstudiantes; i++) {
            if (estudiantes[i].getNombre().equalsIgnoreCase(nombre)) {
                return estudiantes[i];
            }
        }
        return null; // no encontrado
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la carrera no puede estar vacío.");
        }
        this.nombre = nombre;
    }

    public Estudiante[] getEstudiantes() {
        return estudiantes;
    }
}
