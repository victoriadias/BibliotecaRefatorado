package model;

public class Livro {
    private int id;
    private String titulo;
    private String genero;
    private int quantidade;

    public Livro() {
    }

    public Livro(int id, String titulo, String genero, int quantidade) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.quantidade = quantidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}