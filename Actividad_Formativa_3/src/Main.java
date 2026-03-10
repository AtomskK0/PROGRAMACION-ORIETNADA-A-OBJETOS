import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Gestorestudiantes gestor = new Gestorestudiantes();

        int opcion;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Agregar estudiante becado");
            System.out.println("3. Agregar estudiante de posgrado");
            System.out.println("4. Mostrar estudiantes");
            System.out.println("5. Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                // Crea un objeto de la clase base Estudiante
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Licenciatura: ");
                    String licenciatura = sc.nextLine();

                    Estudiante e = new Estudiante(nombre, edad, licenciatura);
                    gestor.agregar(e);
                    break;

                // Crea un objeto de la subclase EstudianteBecado
                case 2:
                    System.out.print("Nombre: ");
                    String nombreB = sc.nextLine();
                    System.out.print("Edad: ");
                    int edadB = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Licenciatura: ");
                    String licenciaturaB = sc.nextLine();
                    System.out.print("Monto de beca: ");
                    double monto = sc.nextDouble();
                    sc.nextLine();

                    Estudiantebecado eb = new Estudiantebecado(nombreB, edadB, licenciaturaB, monto);
                    gestor.agregar(eb);
                    break;

                // Crea un objeto de la subclase EstudiantePosgrado
                case 3:
                    System.out.print("Nombre: ");
                    String nombreP = sc.nextLine();
                    System.out.print("Edad: ");
                    int edadP = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Licenciatura: ");
                    String licenciaturaP = sc.nextLine();
                    System.out.print("Nombre del posgrado: ");
                    String posgrado = sc.nextLine();

                    Estudianteposgrado ep = new Estudianteposgrado(nombreP, edadP, licenciaturaP, posgrado);
                    gestor.agregar(ep);
                    break;

                case 4:
                    gestor.mostrarTodos();
                    break;
            }
        } while (opcion != 5);
        sc.close();
    }
}