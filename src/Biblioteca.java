import java.util.LinkedList;

public class Biblioteca {

    // Atributo
    private LinkedList<Libro> libros;


    // Constructor
    public Biblioteca() {
        libros = new LinkedList<>();
    }


    public void agregarLibro(Libro libro) {
        libros.add(libro);
        System.out.println("Libro añadido: " + libro.getTitulo());
    }

    public void mostrarLibros() {
        for (Libro libro : libros) {
            System.out.println(libro.getTitulo() + " - " + libro.getAutor());
        }
    }
}