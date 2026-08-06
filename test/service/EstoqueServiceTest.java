package service;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class EstoqueServiceTest {

    private EstoqueService estoque;

    @Before
    public void setUp() {
        estoque = new EstoqueService();
    }

    @Test
    public void testTemEstoqueDisponivel() {
        assertTrue(estoque.temEstoqueDisponivel(10, 3));
    }

    @Test
    public void testEstoqueExatamenteIgualAoPedido() {
        assertTrue(estoque.temEstoqueDisponivel(3, 3));
    }

    @Test
    public void testEstoqueInsuficiente() {
        assertFalse(estoque.temEstoqueDisponivel(2, 3));
    }

    @Test
    public void testEstoqueZeradoNaoLibera() {
        assertFalse(estoque.temEstoqueDisponivel(0, 1));
    }

    @Test
    public void testPedidoComQuantidadeZero() {
        assertFalse(estoque.temEstoqueDisponivel(10, 0));
    }

    @Test
    public void testBaixarEstoque() {
        assertEquals(7, estoque.baixarEstoque(10, 3));
    }

    @Test
    public void testBaixarTodoOEstoque() {
        assertEquals(0, estoque.baixarEstoque(4, 4));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBaixarEstoqueMaiorQueODisponivel() {
        estoque.baixarEstoque(2, 5);
    }

    @Test
    public void testReporEstoqueAposDevolucao() {
        assertEquals(10, estoque.reporEstoque(7, 3));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testReporEstoqueComQuantidadeInvalida() {
        estoque.reporEstoque(7, 0);
    }
}
