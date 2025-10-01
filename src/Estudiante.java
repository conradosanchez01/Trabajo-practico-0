public class Estudiante {
    
    private String nombre ;
    private String apellido ;
    private int edad ;
    private String carrera ;
    private double promedio ;

    //parte2
    //Agrega un atributo `materias` en la clase `Estudiante` que represente un listado de materias. 
    private Materia[] materias; //listado de objetos de tipo Materia
   private int cantidadMaterias; // para saber cuántas materias se cargaron
   
    public Estudiante(String nombre, String apellido, int edad, String carrera, double promedio) 
    {
        setNombre(nombre);     // usamos setters para validar
        setApellido(apellido);
        setEdad(edad);
        setCarrera(carrera);
        setPromedio(promedio);
       // inicializamos el array vacío con espacio para 10 materias
          this.materias = new Materia[10];
        this.cantidadMaterias = 0;
    }

// Método para agregar materia
public void agregarMateria(Materia materia) {
    if (cantidadMaterias < materias.length) {
        materias[cantidadMaterias] = materia;
        cantidadMaterias++;
    }
}
// Método para obtener materias
public Materia[] getMaterias() {
    return materias;
}




  // // Método para calcular promedio
public double calcularPromedio() {
    if (cantidadMaterias == 0) return 0;
    double suma = 0;
    for (int i = 0; i < cantidadMaterias; i++) {
        suma += materias[i].getCalificacion();
    }
    return suma / cantidadMaterias;
}











      // 🔑 Getters y Setters con validaciones
    public String getNombre() 
    {
        return nombre;
    }

    public void setNombre(String nombre) 
    {
        if (nombre == null || nombre.trim().isEmpty()) 
        {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre;
    }

    public String getApellido() 
    {
        return apellido;
    }

    public void setApellido(String apellido) 
    {
        if (apellido == null || apellido.trim().isEmpty()) 
        {
            throw new IllegalArgumentException("El apellido no puede estar vacío.");
        }
        this.apellido = apellido;
    }

    public int getEdad() 
    {
        return edad;
    }

    public void setEdad(int edad) 
    {
        if (edad <= 16) 
        {
            throw new IllegalArgumentException("La edad debe ser mayor a 16 años.");
        }
        this.edad = edad;
    }

    public String getCarrera() 
    {
        return carrera;
    }

    public void setCarrera(String carrera) 
    {
        if (carrera == null || carrera.trim().isEmpty()) 
        {
            throw new IllegalArgumentException("La carrera no puede estar vacía.");
        }
        this.carrera = carrera;
    }

    public double getPromedio() 
    {
        return promedio;
    }

    public void setPromedio(double promedio) 
    {
        if (promedio < 0 || promedio > 10) 
        {
            throw new IllegalArgumentException("El promedio debe estar entre 0 y 10.");
        }
        this.promedio = promedio;
    }
}