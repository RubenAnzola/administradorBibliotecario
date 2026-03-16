package modelo;


public class Libro {
    private Long id;
    private String isbn;
    private String titulo;
    private Autor autor;
    private Editorial editorial;

    public Libro(Long id, String isbn, String titulo, Autor autor, Editorial editorial) {
        this.id = id;
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
    }

    public Libro(String isbn,Autor autor, String titulo, Editorial editorial) {
        this.isbn = isbn;
        this.autor = autor;
        this.titulo = titulo;
        this.editorial = editorial;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }
    public Editorial getEditorial() { return editorial; }
    public void setEditorial(Editorial editorial) { this.editorial = editorial; }
}