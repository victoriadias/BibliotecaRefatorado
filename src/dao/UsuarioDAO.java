package dao;

import db.ConnectionFactory;
import model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {

    public Usuario login(String username, String senha) throws Exception {
        String sql = """
                SELECT id, username, senha, perfil, ativo
                FROM usuarios
                WHERE username = ? AND senha = ? AND ativo = 1
                """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, senha);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("senha"),
                            rs.getString("perfil"),
                            rs.getBoolean("ativo")
                    );
                }
            }
        }

        return null;
    }

    public void inserir(Usuario usuario) throws Exception {
        String sql = "INSERT INTO usuarios (username, senha, perfil, ativo) VALUES (?, ?, ?, ?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getUsername());
            ps.setString(2, usuario.getSenha());
            ps.setString(3, usuario.getPerfil());
            ps.setBoolean(4, usuario.isAtivo());
            ps.executeUpdate();
        }
    }
}