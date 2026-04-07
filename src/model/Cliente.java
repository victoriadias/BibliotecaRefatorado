package model;

public class Cliente {
    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String livro;
    private int quantidade;
    private double valor;
    private String statusPagamento;

    public Cliente() {
    }

    public Cliente(int id, String nome, String email, String telefone,
                   String livro, int quantidade, double valor, String statusPagamento) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.livro = livro;
        this.quantidade = quantidade;
        this.valor = valor;
        this.statusPagamento = statusPagamento;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getLivro() { return livro; }
    public void setLivro(String livro) { this.livro = livro; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public String getStatusPagamento() { return statusPagamento; }
    public void setStatusPagamento(String statusPagamento) { this.statusPagamento = statusPagamento; }
}