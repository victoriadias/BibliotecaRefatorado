package service;

public class ValidacaoService {

    public boolean nomeValido(String nome) {
        return nome != null && nome.trim().length() >= 3;
    }

    public boolean emailValido(String email) {
        if (email == null) {
            return false;
        }

        String valor = email.trim();

        if (valor.isEmpty() || valor.contains(" ")) {
            return false;
        }

        int arroba = valor.indexOf('@');
        int ponto = valor.lastIndexOf('.');

        return arroba > 0 && ponto > arroba + 1 && ponto < valor.length() - 1;
    }

    public boolean telefoneValido(String telefone) {
        if (telefone == null) {
            return false;
        }

        String numeros = telefone.replaceAll("[^0-9]", "");

        return numeros.length() == 10 || numeros.length() == 11;
    }

    public boolean perfilValido(String perfil) {
        if (perfil == null) {
            return false;
        }

        String valor = perfil.trim().toUpperCase();

        return valor.equals("ADMIN")
                || valor.equals("ATENDENTE")
                || valor.equals("BIBLIOTECARIO");
    }

    public boolean podeEditarLivro(String perfil) {
        if (perfil == null) {
            return false;
        }

        String valor = perfil.trim().toUpperCase();

        return valor.equals("ADMIN") || valor.equals("BIBLIOTECARIO");
    }
}
