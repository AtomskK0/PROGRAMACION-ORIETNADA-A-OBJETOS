import java.util.ArrayList;

// Clase que maneja la lista de estudiantes.
// Acepta objetos de Estudiante y cualquier subclase (polimorfismo).
public class Gestorestudiantes {

    // La lista usa el tipo base Estudiante, pero puede
    // almacenar EstudianteBecado y EstudiantePosgrado tambien.
    private ArrayList<Estudiante> lista = new ArrayList<>();

    // Metodo para agregar cualquier tipo de estudiante
    public void agregar(Estudiante e) {
        lista.add(e);
    }

    // Metodo para mostrar todos los estudiantes.
    // Cada objeto llama a su propia version de mostrarInfo().
    public void mostrarTodos() {
        for (Estudiante e : lista) {
            e.mostrarInfo();
        }
    }
}