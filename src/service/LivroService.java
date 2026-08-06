package service;

import dao.LivroDAO;
import model.Livro;
import java.util.List;

public class LivroService {

    private final LivroDAO livroDAO = new LivroDAO();

    private final EstoqueService estoqueService = new EstoqueService();
    private final ValidacaoService validacaoService = new ValidacaoService();

    public void cadastrarLivro(String titulo, String genero, int quantidade) throws Exception {
        if (titulo == null || titulo.isBlank()) {
            throw new Exception("Título obrigatório.");
        }

        if (quantidade < 0) {
            throw new Exception("Quantidade inválida.");
        }

        Livro livro = new Livro(0, titulo, genero, quantidade);
        livroDAO.inserir(livro);
    }

    public List<Livro> listarLivros() throws Exception {
        return livroDAO.listarTodos();
    }

    public void atualizarQuantidade(int id, int novaQtd, String perfil) throws Exception {
        if (!validacaoService.podeEditarLivro(perfil)) {
            throw new Exception("Você não tem permissão para alterar o estoque.");
        }

        atualizarQuantidade(id, novaQtd);
    }

    public void atualizarQuantidade(int id, int novaQtd) throws Exception {
        if (novaQtd < 0) {
            throw new Exception("Quantidade não pode ser negativa.");
        }

        livroDAO.atualizarQuantidade(id, novaQtd);
    }

    public void darBaixaNoEstoque(int id, int quantidade) throws Exception {
        Livro livro = livroDAO.buscarPorId(id);

        if (livro == null) {
            throw new Exception("Livro não encontrado.");
        }

        int novoEstoque = estoqueService.baixarEstoque(livro.getQuantidade(), quantidade);
        livroDAO.atualizarQuantidade(id, novoEstoque);
    }
}
