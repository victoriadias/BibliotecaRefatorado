package service;

import dao.LivroDAO;
import model.Livro;
import java.util.List;

public class LivroService {

    private final LivroDAO livroDAO = new LivroDAO();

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

    public void atualizarQuantidade(int id, int novaQtd) throws Exception {
        if (novaQtd < 0) {
            throw new Exception("Quantidade não pode ser negativa.");
        }

        livroDAO.atualizarQuantidade(id, novaQtd);
    }
}