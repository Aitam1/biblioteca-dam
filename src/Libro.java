public class Libro {

    // Atributos
    private String titulo;
    private String autor;


    // Constructor
    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    // Getter
    public String getTitulo() { return titulo; }

    public String getAutor() { return autor; }
}