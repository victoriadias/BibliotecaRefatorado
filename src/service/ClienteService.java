package service;

import dao.ClienteDAO;
import model.Cliente;

public class ClienteService {

    private final ClienteDAO clienteDAO = new ClienteDAO();

    private final CalculoAluguelService calculoService = new CalculoAluguelService();
    private final ValidacaoService validacaoService = new ValidacaoService();

    public void cadastrarCliente(String nome, String email, String telefone,
                                 String livro, int quantidade, double valorUnitario) throws Exception {

        if (!validacaoService.nomeValido(nome)) {
            throw new Exception("Nome obrigatório (mínimo 3 letras).");
        }

        if (email != null && !email.isBlank() && !validacaoService.emailValido(email)) {
            throw new Exception("E-mail inválido.");
        }

        if (quantidade <= 0) {
            throw new Exception("Quantidade inválida.");
        }

        Cliente cliente = new Cliente();
        cliente.setNome(nome);
        cliente.setEmail(email);
        cliente.setTelefone(telefone);
        cliente.setLivro(livro);
        cliente.setQuantidade(quantidade);
        cliente.setValor(calculoService.calcularValorComDesconto(quantidade, valorUnitario));
        cliente.setStatusPagamento("PENDENTE");

        clienteDAO.inserir(cliente);
    }
}
