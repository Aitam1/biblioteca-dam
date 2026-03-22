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
        System.out.println("=============================");
        System.out.println("   Catálogo de la Biblioteca  ");
        System.out.println("=============================");
        int i = 1;
        for (Libro libro : libros) {
            System.out.println(i + ". " + libro.getTitulo() + " | Autor: " + libro.getAutor());
            i++;
        }
        System.out.println("=============================");
    }


    public void prestarLibro(String titulo) {
        for (Libro libro : libros) {
            if (libro.getTitulo().equals(titulo)) {
                System.out.println("Libro prestado: " + titulo);
                return;
            }
        }
        System.out.println("Libro no encontrado: " + titulo);
    }


    public void devolverLibro(String titulo) {
        System.out.println("Libro devuelto correctamente: " + titulo);
    }
}