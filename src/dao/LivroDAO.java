package dao;

import db.ConnectionFactory;
import model.Livro;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivroDAO {

    public void inserir(Livro livro) throws Exception {
        String sql = "INSERT INTO livros (titulo, genero, quantidade) VALUES (?, ?, ?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getGenero());
            ps.setInt(3, livro.getQuantidade());
            ps.executeUpdate();
        }
    }

    public List<Livro> listarTodos() throws Exception {
        List<Livro> lista = new ArrayList<>();
        String sql = "SELECT id, titulo, genero, quantidade FROM livros ORDER BY id DESC";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Livro(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("genero"),
                        rs.getInt("quantidade")
                ));
            }
        }

        return lista;
    }

    public Livro buscarPorTitulo(String titulo) throws Exception {
        String sql = "SELECT id, titulo, genero, quantidade FROM livros WHERE titulo = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, titulo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Livro(
                            rs.getInt("id"),
                            rs.getString("titulo"),
                            rs.getString("genero"),
                            rs.getInt("quantidade")
                    );
                }
            }
        }

        return null;
    }

    public Livro buscarPorId(int id) throws Exception {
        String sql = "SELECT id, titulo, genero, quantidade FROM livros WHERE id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Livro(
                            rs.getInt("id"),
                            rs.getString("titulo"),
                            rs.getString("genero"),
                            rs.getInt("quantidade")
                    );
                }
            }
        }

        return null;
    }

    public void atualizarQuantidade(int id, int novaQtd) throws Exception {
        String sql = "UPDATE livros SET quantidade = ? WHERE id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, novaQtd);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }
}