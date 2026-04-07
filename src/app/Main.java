package app;

import model.Usuario;
import model.Livro;
import service.AuthService;
import service.LivroService;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        try {
            AuthService authService = new AuthService();
            LivroService livroService = new LivroService();

            System.out.println("=== TESTE DE LOGIN ===");
            Usuario usuario = authService.autenticar("admin", "admin123");
            System.out.println("Login OK: " + usuario.getUsername() + " | Perfil: " + usuario.getPerfil());

            System.out.println("\n=== TESTE DE CADASTRO DE LIVRO ===");
            livroService.cadastrarLivro("Testando", "Ficcao", 5);
            System.out.println("Livro cadastrado com sucesso.");

            System.out.println("\n=== TESTE DE LISTAGEM ===");
            List<Livro> livros = livroService.listarLivros();
            for (Livro l : livros) {
                System.out.println(l.getId() + " - " + l.getTitulo() + " - " + l.getQuantidade());
            }

            System.out.println("\n=== TESTE FINALIZADO COM SUCESSO ===");

        } catch (Exception e) {
            System.out.println("Erro nos testes: " + e.getMessage());
            e.printStackTrace();
        }
    }
}