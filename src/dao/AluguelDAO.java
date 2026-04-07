package dao;

import db.ConnectionFactory;
import model.Aluguel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AluguelDAO {

    public void inserir(Aluguel aluguel) throws Exception {
        String sql = """
                INSERT INTO alugueis
                (cliente_id, livro_id, quantidade, status)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, aluguel.getClienteId());
            ps.setInt(2, aluguel.getLivroId());
            ps.setInt(3, aluguel.getQuantidade());
            ps.setString(4, aluguel.getStatus());

            ps.executeUpdate();
        }
    }

    public Aluguel buscarAluguelAtivoPorCliente(int clienteId) throws Exception {
        String sql = """
                SELECT id, cliente_id, livro_id, quantidade, status
                FROM alugueis
                WHERE cliente_id = ? AND status = 'ALUGADO'
                ORDER BY id DESC
                LIMIT 1
                """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, clienteId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Aluguel(
                            rs.getInt("id"),
                            rs.getInt("cliente_id"),
                            rs.getInt("livro_id"),
                            rs.getInt("quantidade"),
                            rs.getString("status")
                    );
                }
            }
        }

        return null;
    }

    public Aluguel buscarPorId(int id) throws Exception {
        String sql = """
                SELECT id, cliente_id, livro_id, quantidade, status
                FROM alugueis
                WHERE id = ?
                """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Aluguel(
                            rs.getInt("id"),
                            rs.getInt("cliente_id"),
                            rs.getInt("livro_id"),
                            rs.getInt("quantidade"),
                            rs.getString("status")
                    );
                }
            }
        }

        return null;
    }

    public List<Aluguel> listarTodos() throws Exception {
        List<Aluguel> lista = new ArrayList<>();

        String sql = """
                SELECT id, cliente_id, livro_id, quantidade, status
                FROM alugueis
                ORDER BY id DESC
                """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Aluguel(
                        rs.getInt("id"),
                        rs.getInt("cliente_id"),
                        rs.getInt("livro_id"),
                        rs.getInt("quantidade"),
                        rs.getString("status")
                ));
            }
        }

        return lista;
    }

    public void marcarDevolvido(int aluguelId) throws Exception {
        String sql = "UPDATE alugueis SET status = 'DEVOLVIDO' WHERE id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, aluguelId);
            ps.executeUpdate();
        }
    }

    public void atualizarStatus(int aluguelId, String status) throws Exception {
        String sql = "UPDATE alugueis SET status = ? WHERE id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, aluguelId);
            ps.executeUpdate();
        }
    }

    public void excluir(int id) throws Exception {
        String sql = "DELETE FROM alugueis WHERE id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}