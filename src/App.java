public class App {
    public static void main(String[] args) {

        // 1️⃣ Crear materias
        Materia m1 = new Materia("Matemáticas", 101, 4, 8.5);
        Materia m2 = new Materia("Programación", 102, 5, 9.0);
        Materia m3 = new Materia("Bases de Datos", 103, 4, 7.5);

        // 2️⃣ Crear estudiantes con constructor con parámetros
        Estudiante e1 = new Estudiante("Ana", "García", 20, "Ingeniería", 0);
        Estudiante e2 = new Estudiante("Luis", "Pérez", 22, "Medicina", 0);
        Estudiante e3 = new Estudiante("María", "López", 19, "Derecho", 0);

        // 3️⃣ Asignar materias a los estudiantes
        e1.agregarMateria(m1);
        e1.agregarMateria(m2);

        e2.agregarMateria(m2);
        e2.agregarMateria(m3);

        e3.agregarMateria(m1);
        e3.agregarMateria(m3);

        // 4️⃣ Calcular promedios según materias y actualizar atributo promedio
        e1.setPromedio(e1.calcularPromedio());
        e2.setPromedio(e2.calcularPromedio());
        e3.setPromedio(e3.calcularPromedio());

        // 5️⃣ Crear carrera con capacidad para 3 estudiantes
        Carrera carrera = new Carrera("Ingeniería en Sistemas", 3);

        // 6️⃣ Agregar estudiantes a la carrera
        carrera.agregarEstudiante(e1);
        carrera.agregarEstudiante(e2);
        carrera.agregarEstudiante(e3);

        // 7️⃣ Listar todos los estudiantes de la carrera con su promedio
        carrera.listarEstudiantes();

        // 8️⃣ Buscar un estudiante por nombre
        Estudiante buscado = carrera.buscarEstudiante("Ana");
        if (buscado != null) {
            System.out.println("\nEstudiante encontrado: " + buscado.getNombre());
            System.out.println("Materias y calificaciones:");
            for (int i = 0; i < buscado.getMaterias().length; i++) {
                Materia mat = buscado.getMaterias()[i];
                if (mat != null) {
                    System.out.println(" - " + mat.getNombre() + ": " + mat.getCalificacion());
                }
            }
        } else {
            System.out.println("Estudiante no encontrado.");
        }
    }
}
