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

    public void alugarLivro(String nomeCliente, String email, String telefone,
                            String tituloLivro, int quantidade, double valor) throws Exception {

        Livro livro = livroDAO.buscarPorTitulo(tituloLivro);

        if (livro == null) {
            throw new Exception("Livro não encontrado.");
        }

        if (livro.getQuantidade() < quantidade) {
            throw new Exception("Estoque insuficiente.");
        }

        Cliente cliente = new Cliente();
        cliente.setNome(nomeCliente);
        cliente.setEmail(email);
        cliente.setTelefone(telefone);
        cliente.setLivro(tituloLivro);
        cliente.setQuantidade(quantidade);
        cliente.setValor(valor);
        cliente.setStatusPagamento("PENDENTE");

        int clienteId = clienteDAO.inserirERetornarId(cliente);

        livroDAO.atualizarQuantidade(livro.getId(), livro.getQuantidade() - quantidade);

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

        livroDAO.atualizarQuantidade(
                livro.getId(),
                livro.getQuantidade() + aluguel.getQuantidade()
        );

        aluguelDAO.marcarDevolvido(aluguel.getId());
        clienteDAO.marcarComoPago(clienteId);
    }
}