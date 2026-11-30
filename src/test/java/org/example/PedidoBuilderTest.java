package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class PedidoBuilderTest {

    @Test
    void montaUmPedidoValido() {
        Pedido pedido = new PedidoBuilder()
                .setNumero(1)
                .setCliente(new Cliente("Ana"))
                .addItem(new Item("Hamburguer", 25.0f))
                .build();

        assertEquals(1, pedido.getNumero());
        assertEquals("Ana", pedido.getCliente().getNome());
    }

    @Test
    void usaValoresPadraoQuandoNaoInformados() {
        Pedido pedido = Fixture.pedidoBalcao();

        assertEquals("Dinheiro", pedido.getFormaPagamento());
        assertEquals(0.0f, pedido.getDescontoPercentual());
        assertFalse(pedido.isDelivery());
    }

    @Test
    void comEnderecoOPedidoEDelivery() {
        assertTrue(Fixture.pedidoDelivery().isDelivery());
    }

    @Test
    void rejeitaPedidoSemNumero() {
        try {
            new PedidoBuilder().setCliente(new Cliente("Ana")).addItem(new Item("Batata", 10.0f)).build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Número inválido", e.getMessage());
        }
    }

    @Test
    void rejeitaPedidoSemCliente() {
        try {
            new PedidoBuilder().setNumero(1).addItem(new Item("Batata", 10.0f)).build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Cliente inválido", e.getMessage());
        }
    }

    @Test
    void rejeitaPedidoSemItens() {
        try {
            new PedidoBuilder().setNumero(1).setCliente(new Cliente("Ana")).build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Pedido sem itens", e.getMessage());
        }
    }

    @Test
    void rejeitaDescontoInvalido() {
        try {
            new PedidoBuilder().setNumero(1).setCliente(new Cliente("Ana"))
                    .addItem(new Item("Batata", 10.0f)).setDescontoPercentual(150.0f).build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Desconto inválido", e.getMessage());
        }
    }
}
