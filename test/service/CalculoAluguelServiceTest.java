package service;

import java.time.LocalDate;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CalculoAluguelServiceTest {

    private CalculoAluguelService calculo;

    @Before
    public void setUp() {
        calculo = new CalculoAluguelService();
    }

    @Test
    public void testCalcularValorTotalDeDoisLivros() {
        double resultado = calculo.calcularValorTotal(2, 10.00);
        assertEquals(20.00, resultado, 0.001);
    }

    @Test
    public void testCalcularValorTotalComValorQuebrado() {
        double resultado = calculo.calcularValorTotal(3, 7.90);
        assertEquals(23.70, resultado, 0.001);
    }

    @Test
    public void testCalcularValorTotalDeUmLivro() {
        double resultado = calculo.calcularValorTotal(1, 15.50);
        assertEquals(15.50, resultado, 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalcularValorTotalComQuantidadeZero() {
        calculo.calcularValorTotal(0, 10.00);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalcularValorTotalComQuantidadeNegativa() {
        calculo.calcularValorTotal(-2, 10.00);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalcularValorTotalComValorNegativo() {
        calculo.calcularValorTotal(2, -10.00);
    }

    @Test
    public void testNaoAplicarDescontoAbaixoDaQuantidadeMinima() {
        double resultado = calculo.calcularDesconto(2, 20.00);
        assertEquals(0.00, resultado, 0.001);
    }

    @Test
    public void testAplicarDescontoAPartirDeTresLivros() {
        double resultado = calculo.calcularDesconto(3, 30.00);
        assertEquals(3.00, resultado, 0.001);
    }

    @Test
    public void testCalcularValorComDescontoAplicado() {
        double resultado = calculo.calcularValorComDesconto(3, 10.00);
        assertEquals(27.00, resultado, 0.001);
    }

    @Test
    public void testCalcularValorComDescontoSemDireitoAoDesconto() {
        double resultado = calculo.calcularValorComDesconto(2, 10.00);
        assertEquals(20.00, resultado, 0.001);
    }

    @Test
    public void testCalcularDataPrevistaComPrazoPadrao() {
        LocalDate retirada = LocalDate.of(2026, 3, 10);
        LocalDate prevista = calculo.calcularDataPrevistaDevolucao(retirada);
        assertEquals(LocalDate.of(2026, 3, 17), prevista);
    }

    @Test
    public void testCalcularDataPrevistaComPrazoInformado() {
        LocalDate retirada = LocalDate.of(2026, 3, 10);
        LocalDate prevista = calculo.calcularDataPrevistaDevolucao(retirada, 15);
        assertEquals(LocalDate.of(2026, 3, 25), prevista);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalcularDataPrevistaComDataNula() {
        calculo.calcularDataPrevistaDevolucao(null);
    }

    @Test
    public void testDiasAtrasoQuandoDevolveAntesDoPrazo() {
        LocalDate prevista = LocalDate.of(2026, 3, 17);
        LocalDate devolucao = LocalDate.of(2026, 3, 15);
        assertEquals(0, calculo.calcularDiasAtraso(prevista, devolucao));
    }

    @Test
    public void testDiasAtrasoQuandoDevolveNoDiaDoPrazo() {
        LocalDate prevista = LocalDate.of(2026, 3, 17);
        assertEquals(0, calculo.calcularDiasAtraso(prevista, prevista));
    }

    @Test
    public void testDiasAtrasoQuandoDevolveDepoisDoPrazo() {
        LocalDate prevista = LocalDate.of(2026, 3, 17);
        LocalDate devolucao = LocalDate.of(2026, 3, 22);
        assertEquals(5, calculo.calcularDiasAtraso(prevista, devolucao));
    }

    @Test
    public void testCalcularMultaSemAtraso() {
        assertEquals(0.00, calculo.calcularMulta(0, 2), 0.001);
    }

    @Test
    public void testCalcularMultaComCincoDiasDeAtraso() {
        assertEquals(15.00, calculo.calcularMulta(5, 2), 0.001);
    }

    @Test
    public void testCalcularMultaDeUmLivroComUmDia() {
        assertEquals(1.50, calculo.calcularMulta(1, 1), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalcularMultaComQuantidadeInvalida() {
        calculo.calcularMulta(3, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalcularMultaComDiasNegativos() {
        calculo.calcularMulta(-1, 2);
    }

    @Test
    public void testCalcularValorFinalComMulta() {
        assertEquals(42.00, calculo.calcularValorFinal(27.00, 15.00), 0.001);
    }

    @Test
    public void testCalcularValorFinalSemMulta() {
        assertEquals(27.00, calculo.calcularValorFinal(27.00, 0.00), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalcularValorFinalComValorNegativo() {
        calculo.calcularValorFinal(-5.00, 0.00);
    }

    @Test
    public void testFluxoCompletoDeDevolucaoComAtraso() {
        int quantidade = 3;
        double valorUnitario = 10.00;

        LocalDate retirada = LocalDate.of(2026, 3, 10);
        LocalDate prevista = calculo.calcularDataPrevistaDevolucao(retirada);
        LocalDate devolucao = LocalDate.of(2026, 3, 20);

        double valorAluguel = calculo.calcularValorComDesconto(quantidade, valorUnitario);
        int diasAtraso = calculo.calcularDiasAtraso(prevista, devolucao);
        double multa = calculo.calcularMulta(diasAtraso, quantidade);
        double valorFinal = calculo.calcularValorFinal(valorAluguel, multa);

        assertEquals(27.00, valorAluguel, 0.001);
        assertEquals(3, diasAtraso);
        assertEquals(13.50, multa, 0.001);
        assertEquals(40.50, valorFinal, 0.001);
    }
}
