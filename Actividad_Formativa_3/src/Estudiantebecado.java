// Clase derivada (subclase) que hereda de Estudiante.
// Representa a un estudiante que cuenta con una beca.
// Reutiliza nombre, edad y licenciatura de la clase base.
public class Estudiantebecado extends Estudiante {

    // Atributo exclusivo de esta subclase
    private double montoBeca;

    // Constructor: llama al constructor de la clase base con super()
    // y agrega el atributo propio montoBeca.
    public Estudiantebecado(String nombre, int edad, String licenciatura, double montoBeca) {
        super(nombre, edad, licenciatura); // Hereda atributos de Estudiante
        this.montoBeca = montoBeca;
    }

    // Metodo exclusivo de esta subclase para mostrar la beca
    public void mostrarBeca() {
        System.out.println("Monto de beca: $" + montoBeca);
    }

    // Sobrescritura de mostrarInfo() para incluir tambien la beca
    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // Reutiliza el metodo de la clase base
        mostrarBeca();       // Agrega informacion extra de la subclase
    }
}
