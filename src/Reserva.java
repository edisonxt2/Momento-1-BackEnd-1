import java.util.ArrayList;
import java.util.Scanner;

public class Reserva {

    private Libro libro;
    private String nombreUsuario;
    private String cedula;


    public Reserva(Libro libro, String nombreUsuario, String cedula) {
        this.libro = libro;
        this.nombreUsuario = nombreUsuario;
        this.cedula = cedula;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public static void reservarLibro(Scanner sc, ArrayList<Reserva> listaReservas, ArrayList<Libro> listaLibros) {
        if (listaLibros.isEmpty()) {
            System.out.println("No hay libros disponibles para reservar.");
            return;
        }

        for (int i = 0; i <= listaLibros.size(); i++) {
            System.out.println(i + ". " + listaLibros.get(i).getNombre());
        }

        System.out.print("Ingrese el ID del libro a reservar: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (id < 0 || id >= listaLibros.size()) {
            System.out.println("ID inválido.");
            return;
        }

        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese su cédula: ");
        String cedula = sc.nextLine();

        Reserva nuevaReserva = new Reserva(listaLibros.get(id), nombre, cedula);
        listaReservas.add(nuevaReserva);

        System.out.println("Reserva creada correctamente.");
    }

    public static void consultarReservas(ArrayList<Reserva> listaReservas) {

        if (listaReservas.isEmpty()) {
            System.out.println("No hay reservas.");
            return;
        }

        for (int i = 0; i < listaReservas.size(); i++) {
            Reserva r = listaReservas.get(i);
            System.out.println(i + ". Libro: " + r.getLibro().getNombre()
                    + " | Usuario: " + r.getNombreUsuario()
                    + " | Cédula: " + r.getCedula());
        }
    }

    public static void editarReserva(Scanner sc, ArrayList<Reserva> listaReservas, ArrayList<Libro> listaLibros) {

        consultarReservas(listaReservas);

        if (listaReservas.isEmpty()) return;

        System.out.print("Ingrese el ID de la reserva a editar: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (id < 0 || id >= listaReservas.size()) {
            System.out.println("ID inválido.");
            return;
        }

        Reserva r = listaReservas.get(id);

        System.out.println("1. Cambiar libro");
        System.out.println("2. Cambiar nombre");
        System.out.println("3. Cambiar cédula");
        System.out.print("Seleccione una opción: ");
        int op = sc.nextInt();
        sc.nextLine();

        switch (op) {
            case 1:
                for (int i = 0; i < listaLibros.size(); i++) {
                    System.out.println(i + ". " + listaLibros.get(i).getNombre());
                }
                System.out.print("Nuevo ID del libro: ");
                int idLibro = sc.nextInt();
                sc.nextLine();
                if (idLibro >= 0 && idLibro < listaLibros.size()) {
                    r.setLibro(listaLibros.get(idLibro));
                } else {
                    System.out.println("ID inválido.");
                }
                break;

            case 2:
                System.out.print("Nuevo nombre: ");
                r.setNombreUsuario(sc.nextLine());
                break;

            case 3:
                System.out.print("Nueva cédula: ");
                r.setCedula(sc.nextLine());
                break;

            default:
                System.out.println("Opción inválida.");
        }

        System.out.println("Reserva editada correctamente.");
    }

    public static void eliminarReserva(Scanner sc, ArrayList<Reserva> listaReservas) {

        consultarReservas(listaReservas);

        if (listaReservas.isEmpty()) return;

        System.out.print("Ingrese el ID de la reserva a eliminar: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (id < 0 || id >= listaReservas.size()) {
            System.out.println("ID inválido.");
            return;
        }

        listaReservas.remove(id);
        System.out.println("Reserva eliminada correctamente.");
    }
}
