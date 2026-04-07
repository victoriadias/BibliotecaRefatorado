package model;

public class Aluguel {
    private int id;
    private int clienteId;
    private int livroId;
    private int quantidade;
    private String status;

    public Aluguel() {
    }

    public Aluguel(int id, int clienteId, int livroId, int quantidade, String status) {
        this.id = id;
        this.clienteId = clienteId;
        this.livroId = livroId;
        this.quantidade = quantidade;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }

    public int getLivroId() { return livroId; }
    public void setLivroId(int livroId) { this.livroId = livroId; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}