
public class Main {

    public static void main(String[] args) {

        Biblioteca bib = new Biblioteca();

        bib.agregarLibro(new Libro("El Quijote", "Cervantes"));
        bib.agregarLibro(new Libro("1984", "Orwell"));

        bib.mostrarLibros();

    }
}