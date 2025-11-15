import java.util.Scanner;


public class Libro {

    private String nombre;

    public Libro(String nombre) {
        this.nombre = nombre;
    }

    public static Libro agregarLibro(Scanner sc) {
        System.out.print("Ingrese el nombre del libro: ");
        String nombreLibro = sc.nextLine();
        return new Libro(nombreLibro);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
