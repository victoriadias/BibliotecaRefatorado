package dao;

import db.ConnectionFactory;
import model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public void inserir(Cliente cliente) throws Exception {
        String sql = """
                INSERT INTO clientes
                (nome, email, telefone, livro, quantidade, valor, status_pagamento)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNome());
            ps.setString(2, cliente.getEmail());
            ps.setString(3, cliente.getTelefone());
            ps.setString(4, cliente.getLivro());
            ps.setInt(5, cliente.getQuantidade());
            ps.setDouble(6, cliente.getValor());
            ps.setString(7, cliente.getStatusPagamento());

            ps.executeUpdate();
        }
    }

    public int inserirERetornarId(Cliente cliente) throws Exception {
        String sql = """
                INSERT INTO clientes
                (nome, email, telefone, livro, quantidade, valor, status_pagamento)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, cliente.getNome());
            ps.setString(2, cliente.getEmail());
            ps.setString(3, cliente.getTelefone());
            ps.setString(4, cliente.getLivro());
            ps.setInt(5, cliente.getQuantidade());
            ps.setDouble(6, cliente.getValor());
            ps.setString(7, cliente.getStatusPagamento());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        throw new Exception("Não foi possível obter o ID do cliente inserido.");
    }

    public List<Cliente> listarTodos() throws Exception {
        List<Cliente> lista = new ArrayList<>();

        String sql = """
                SELECT id, nome, email, telefone, livro, quantidade, valor, status_pagamento
                FROM clientes
                ORDER BY id DESC
                """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("telefone"),
                        rs.getString("livro"),
                        rs.getInt("quantidade"),
                        rs.getDouble("valor"),
                        rs.getString("status_pagamento")
                );

                lista.add(cliente);
            }
        }

        return lista;
    }

    public Cliente buscarPorId(int id) throws Exception {
        String sql = """
                SELECT id, nome, email, telefone, livro, quantidade, valor, status_pagamento
                FROM clientes
                WHERE id = ?
                """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("email"),
                            rs.getString("telefone"),
                            rs.getString("livro"),
                            rs.getInt("quantidade"),
                            rs.getDouble("valor"),
                            rs.getString("status_pagamento")
                    );
                }
            }
        }

        return null;
    }

    public void marcarComoPago(int clienteId) throws Exception {
        String sql = "UPDATE clientes SET status_pagamento = 'PAGO' WHERE id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, clienteId);
            ps.executeUpdate();
        }
    }

    public void atualizarStatusPagamento(int clienteId, String status) throws Exception {
        String sql = "UPDATE clientes SET status_pagamento = ? WHERE id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, clienteId);
            ps.executeUpdate();
        }
    }

    public void excluir(int id) throws Exception {
        String sql = "DELETE FROM clientes WHERE id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}