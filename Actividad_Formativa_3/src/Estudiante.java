// Clase base (superclase) que representa a un estudiante general.
// De esta clase heredarán EstudianteBecado y EstudiantePosgrado.
public class Estudiante {

    // Atributos de la clase base
    private String nombre;
    private int edad;
    private String licenciatura;

    // Constructor de la clase base
    public Estudiante(String nombre, int edad, String licenciatura) {
        this.nombre = nombre;
        this.edad = edad;
        this.licenciatura = licenciatura;
    }

    // Metodo que muestra la informacion del estudiante.
    // Las clases derivadas pueden sobrescribir este metodo.
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Licenciatura: " + licenciatura);
        System.out.println("-------------------");
    }

    // Getters
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getLicenciatura() { return licenciatura; }

    // Setter
    public void setEdad(int edad) { this.edad = edad; }
}
