package service;

import dao.ClienteDAO;
import model.Cliente;

public class ClienteService {

    private final ClienteDAO clienteDAO = new ClienteDAO();

    public void cadastrarCliente(String nome, String email, String telefone,
                                 String livro, int quantidade, double valor) throws Exception {

        if (nome == null || nome.isBlank()) {
            throw new Exception("Nome obrigatório.");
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
        cliente.setValor(valor);
        cliente.setStatusPagamento("PENDENTE");

        clienteDAO.inserir(cliente);
    }
}