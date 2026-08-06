package service;

public class EstoqueService {

    public boolean temEstoqueDisponivel(int estoqueAtual, int quantidadeDesejada) {
        if (quantidadeDesejada <= 0) {
            return false;
        }

        if (estoqueAtual < 0) {
            return false;
        }

        return estoqueAtual >= quantidadeDesejada;
    }

    public int baixarEstoque(int estoqueAtual, int quantidade) {
        if (!temEstoqueDisponivel(estoqueAtual, quantidade)) {
            throw new IllegalArgumentException("Estoque insuficiente.");
        }

        return estoqueAtual - quantidade;
    }

    public int reporEstoque(int estoqueAtual, int quantidade) {
        if (estoqueAtual < 0) {
            throw new IllegalArgumentException("Estoque nao pode ser negativo.");
        }

        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }

        return estoqueAtual + quantidade;
    }
}
