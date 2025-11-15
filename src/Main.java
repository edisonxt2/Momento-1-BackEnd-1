import java.util.ArrayList;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Libro> listaLibros = new ArrayList<>();
        ArrayList<Reserva> listaReservas = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\n1. Agregar libro");
            System.out.println("2. Ver lista de libros");
            System.out.println("3. Reservar libro");
            System.out.println("4. Consultar reservas");
            System.out.println("5. Editar reserva");
            System.out.println("6. Eliminar reserva");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    Libro nuevo = Libro.agregarLibro(sc);
                    listaLibros.add(nuevo);
                    break;

                case 2:
                    if (listaLibros.isEmpty()) {
                        System.out.println("No hay libros.");
                    } else {
                        for (int i = 0; i < listaLibros.size(); i++) {
                            System.out.println(i + ". " + listaLibros.get(i).getNombre());
                        }
                    }
                    break;

                case 3:
                    Reserva.reservarLibro(sc, listaReservas, listaLibros);
                    break;

                case 4:
                    Reserva.consultarReservas(listaReservas);
                    break;

                case 5:
                    Reserva.editarReserva(sc, listaReservas, listaLibros);
                    break;

                case 6:
                    Reserva.eliminarReserva(sc, listaReservas);
                    break;

                case 7:
                    System.out.println("Hasta pronto.");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 7);
    }
}
