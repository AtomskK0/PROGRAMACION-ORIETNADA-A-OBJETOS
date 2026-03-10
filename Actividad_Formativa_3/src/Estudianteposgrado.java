// Clase derivada (subclase) que hereda de Estudiante.
// Representa a un estudiante que cursa un posgrado.
// Reutiliza nombre, edad y licenciatura de la clase base.
public class Estudianteposgrado extends Estudiante {

    // Atributo exclusivo de esta subclase
    private String nombrePosgrado;

    // Constructor: llama al constructor de la clase base con super()
    // y agrega el atributo propio nombrePosgrado.
    public Estudianteposgrado(String nombre, int edad, String licenciatura, String nombrePosgrado) {
        super(nombre, edad, licenciatura); // Hereda atributos de Estudiante
        this.nombrePosgrado = nombrePosgrado;
    }

    // Metodo exclusivo de esta subclase para mostrar el posgrado
    public void mostrarPosgrado() {
        System.out.println("Posgrado: " + nombrePosgrado);
    }

    // Sobrescritura de mostrarInfo() para incluir tambien el posgrado
    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // Reutiliza el metodo de la clase base
        mostrarPosgrado();   // Agrega informacion extra de la subclase
    }
}
