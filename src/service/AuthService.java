package service;

import dao.UsuarioDAO;
import model.Usuario;

public class AuthService {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public Usuario autenticar(String username, String senha) throws Exception {
        if (username == null || username.isBlank()) {
            throw new Exception("Usuário obrigatório.");
        }

        if (senha == null || senha.isBlank()) {
            throw new Exception("Senha obrigatória.");
        }

        Usuario usuario = usuarioDAO.login(username, senha);

        if (usuario == null) {
            throw new Exception("Login inválido.");
        }

        return usuario;
    }
}