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
}