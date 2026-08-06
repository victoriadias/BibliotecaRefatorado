package app;

import model.Usuario;
import model.Livro;
import service.AuthService;
import service.CalculoAluguelService;
import service.EstoqueService;
import service.LivroService;
import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        demonstrarRegrasDeCalculo();

        try {
            AuthService authService = new AuthService();
            LivroService livroService = new LivroService();

            System.out.println("\n=== TESTE DE LOGIN ===");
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

    private static void demonstrarRegrasDeCalculo() {
        CalculoAluguelService calculo = new CalculoAluguelService();
        EstoqueService estoque = new EstoqueService();

        int quantidade = 3;
        double valorUnitario = 10.00;

        LocalDate retirada = LocalDate.of(2026, 3, 10);
        LocalDate prevista = calculo.calcularDataPrevistaDevolucao(retirada);
        LocalDate devolucao = LocalDate.of(2026, 3, 20);

        double valorAluguel = calculo.calcularValorComDesconto(quantidade, valorUnitario);
        int diasAtraso = calculo.calcularDiasAtraso(prevista, devolucao);
        double multa = calculo.calcularMulta(diasAtraso, quantidade);
        double valorFinal = calculo.calcularValorFinal(valorAluguel, multa);

        System.out.println("=== REGRAS DE CALCULO DO ALUGUEL ===");
        System.out.println("Quantidade: " + quantidade + " livro(s) a R$ " + valorUnitario);
        System.out.println("Valor com desconto: R$ " + valorAluguel);
        System.out.println("Retirada: " + retirada + " | Prazo ate: " + prevista);
        System.out.println("Devolvido em: " + devolucao + " | Dias de atraso: " + diasAtraso);
        System.out.println("Multa: R$ " + multa);
        System.out.println("Valor final a pagar: R$ " + valorFinal);
        System.out.println("Estoque apos a baixa: " + estoque.baixarEstoque(10, quantidade));
        System.out.println("Estoque apos a devolucao: " + estoque.reporEstoque(7, quantidade));
    }
}
