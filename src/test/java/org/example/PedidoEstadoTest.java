package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class PedidoEstadoTest {

    Pedido pedido;

    @BeforeEach
    void setUp() {
        pedido = Fixture.pedidoBalcao();
    }

    @Test
    void pedidoNovoComecaRecebido() {
        assertEquals("Recebido", pedido.getNomeEstado());
    }

    @Test
    void cadaEstadoTemSeuNome() {
        pedido.setEstado(PedidoEstadoRecebido.getInstance());
        assertEquals("Recebido", pedido.getNomeEstado());
        pedido.setEstado(PedidoEstadoEmPreparo.getInstance());
        assertEquals("Em preparo", pedido.getNomeEstado());
        pedido.setEstado(PedidoEstadoEntregue.getInstance());
        assertEquals("Entregue", pedido.getNomeEstado());
        pedido.setEstado(PedidoEstadoCancelado.getInstance());
        assertEquals("Cancelado", pedido.getNomeEstado());
    }


    @Test
    void pedidoRecebidoPodePreparar() {
        pedido.setEstado(PedidoEstadoRecebido.getInstance());

        assertTrue(pedido.preparar());
        assertEquals("Em preparo", pedido.getNomeEstado());
    }

    @Test
    void pedidoRecebidoNaoPodeEntregar() {
        pedido.setEstado(PedidoEstadoRecebido.getInstance());

        assertFalse(pedido.entregar());
    }

    @Test
    void pedidoRecebidoPodeCancelar() {
        pedido.setEstado(PedidoEstadoRecebido.getInstance());

        assertTrue(pedido.cancelar());
        assertEquals("Cancelado", pedido.getNomeEstado());
    }


    @Test
    void pedidoEmPreparoNaoPodePreparar() {
        pedido.setEstado(PedidoEstadoEmPreparo.getInstance());

        assertFalse(pedido.preparar());
    }

    @Test
    void pedidoEmPreparoPodeEntregar() {
        pedido.setEstado(PedidoEstadoEmPreparo.getInstance());

        assertTrue(pedido.entregar());
        assertEquals("Entregue", pedido.getNomeEstado());
    }

    @Test
    void pedidoEmPreparoPodeCancelar() {
        pedido.setEstado(PedidoEstadoEmPreparo.getInstance());

        assertTrue(pedido.cancelar());
        assertEquals("Cancelado", pedido.getNomeEstado());
    }


    @Test
    void pedidoEntregueNaoPodePreparar() {
        pedido.setEstado(PedidoEstadoEntregue.getInstance());

        assertFalse(pedido.preparar());
    }

    @Test
    void pedidoEntregueNaoPodeEntregar() {
        pedido.setEstado(PedidoEstadoEntregue.getInstance());

        assertFalse(pedido.entregar());
    }

    @Test
    void pedidoEntregueNaoPodeCancelar() {
        pedido.setEstado(PedidoEstadoEntregue.getInstance());

        assertFalse(pedido.cancelar());
    }

    @Test
    void pedidoCanceladoNaoPodePreparar() {
        pedido.setEstado(PedidoEstadoCancelado.getInstance());

        assertFalse(pedido.preparar());
    }

    @Test
    void pedidoCanceladoNaoPodeEntregar() {
        pedido.setEstado(PedidoEstadoCancelado.getInstance());

        assertFalse(pedido.entregar());
    }

    @Test
    void pedidoCanceladoNaoPodeCancelar() {
        pedido.setEstado(PedidoEstadoCancelado.getInstance());

        assertFalse(pedido.cancelar());
    }
}
