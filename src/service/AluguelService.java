package service;

import dao.ClienteDAO;
import dao.LivroDAO;
import dao.AluguelDAO;
import model.Cliente;
import model.Livro;
import model.Aluguel;

public class AluguelService {

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final LivroDAO livroDAO = new LivroDAO();
    private final AluguelDAO aluguelDAO = new AluguelDAO();

    private final CalculoAluguelService calculoService = new CalculoAluguelService();
    private final EstoqueService estoqueService = new EstoqueService();
    private final ValidacaoService validacaoService = new ValidacaoService();

    public void alugarLivro(String nomeCliente, String email, String telefone,
                            String tituloLivro, int quantidade, double valorUnitario) throws Exception {

        if (!validacaoService.nomeValido(nomeCliente)) {
            throw new Exception("Nome do cliente inválido.");
        }

        Livro livro = livroDAO.buscarPorTitulo(tituloLivro);

        if (livro == null) {
            throw new Exception("Livro não encontrado.");
        }

        if (!estoqueService.temEstoqueDisponivel(livro.getQuantidade(), quantidade)) {
            throw new Exception("Estoque insuficiente.");
        }

        double valorTotal = calculoService.calcularValorComDesconto(quantidade, valorUnitario);

        Cliente cliente = new Cliente();
        cliente.setNome(nomeCliente);
        cliente.setEmail(email);
        cliente.setTelefone(telefone);
        cliente.setLivro(tituloLivro);
        cliente.setQuantidade(quantidade);
        cliente.setValor(valorTotal);
        cliente.setStatusPagamento("PENDENTE");

        int clienteId = clienteDAO.inserirERetornarId(cliente);

        int novoEstoque = estoqueService.baixarEstoque(livro.getQuantidade(), quantidade);
        livroDAO.atualizarQuantidade(livro.getId(), novoEstoque);

        Aluguel aluguel = new Aluguel();
        aluguel.setClienteId(clienteId);
        aluguel.setLivroId(livro.getId());
        aluguel.setQuantidade(quantidade);
        aluguel.setStatus("ALUGADO");

        aluguelDAO.inserir(aluguel);
    }

    public void devolverLivro(int clienteId) throws Exception {
        Aluguel aluguel = aluguelDAO.buscarAluguelAtivoPorCliente(clienteId);

        if (aluguel == null) {
            throw new Exception("Nenhum aluguel ativo encontrado.");
        }

        Livro livro = livroDAO.buscarPorId(aluguel.getLivroId());

        int estoqueAtualizado = estoqueService.reporEstoque(
                livro.getQuantidade(),
                aluguel.getQuantidade()
        );

        livroDAO.atualizarQuantidade(livro.getId(), estoqueAtualizado);

        aluguelDAO.marcarDevolvido(aluguel.getId());
        clienteDAO.marcarComoPago(clienteId);
    }
}
