package service;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ValidacaoServiceTest {

    private ValidacaoService validacao;

    @Before
    public void setUp() {
        validacao = new ValidacaoService();
    }

    @Test
    public void testNomeValido() {
        assertTrue(validacao.nomeValido("Victoria"));
    }

    @Test
    public void testNomeComMenosDeTresLetras() {
        assertFalse(validacao.nomeValido("Vi"));
    }

    @Test
    public void testNomeSomenteComEspacos() {
        assertFalse(validacao.nomeValido("   "));
    }

    @Test
    public void testNomeNulo() {
        assertFalse(validacao.nomeValido(null));
    }

    @Test
    public void testEmailValido() {
        assertTrue(validacao.emailValido("cliente@email.com"));
    }

    @Test
    public void testEmailSemArroba() {
        assertFalse(validacao.emailValido("clienteemail.com"));
    }

    @Test
    public void testEmailSemDominio() {
        assertFalse(validacao.emailValido("cliente@email"));
    }

    @Test
    public void testEmailComEspaco() {
        assertFalse(validacao.emailValido("cliente @email.com"));
    }

    @Test
    public void testTelefoneCelularComOnzeDigitos() {
        assertTrue(validacao.telefoneValido("(51) 99999-8888"));
    }

    @Test
    public void testTelefoneFixoComDezDigitos() {
        assertTrue(validacao.telefoneValido("5133334444"));
    }

    @Test
    public void testTelefoneComPoucosDigitos() {
        assertFalse(validacao.telefoneValido("99999"));
    }

    @Test
    public void testPerfilAdminValido() {
        assertTrue(validacao.perfilValido("ADMIN"));
    }

    @Test
    public void testPerfilEmMinusculoContinuaValido() {
        assertTrue(validacao.perfilValido("atendente"));
    }

    @Test
    public void testPerfilInexistente() {
        assertFalse(validacao.perfilValido("GERENTE"));
    }

    @Test
    public void testAdminPodeEditarLivro() {
        assertTrue(validacao.podeEditarLivro("ADMIN"));
    }

    @Test
    public void testBibliotecarioPodeEditarLivro() {
        assertTrue(validacao.podeEditarLivro("BIBLIOTECARIO"));
    }

    @Test
    public void testAtendenteNaoPodeEditarLivro() {
        assertFalse(validacao.podeEditarLivro("ATENDENTE"));
    }
}
