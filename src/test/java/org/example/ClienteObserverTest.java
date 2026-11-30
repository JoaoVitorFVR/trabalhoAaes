package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class ClienteObserverTest {

    @Test
    void clienteEAvisadoAoConfirmarOPedido() {
        Pedido pedido = Fixture.pedidoBalcao();

        pedido.confirmar();

        assertEquals(List.of("Ana: seu pedido #1 está Recebido"), pedido.getCliente().getMensagens());
    }

    @Test
    void clienteEAvisadoACadaMudancaDeEstado() {
        Pedido pedido = Fixture.pedidoBalcao();

        pedido.preparar();
        pedido.entregar();

        assertEquals(List.of(
                "Ana: seu pedido #1 está Em preparo",
                "Ana: seu pedido #1 está Entregue"), pedido.getCliente().getMensagens());
    }

    @Test
    void clienteEAvisadoDoCancelamento() {
        Pedido pedido = Fixture.pedidoBalcao();

        pedido.cancelar();

        assertEquals(List.of("Ana: seu pedido #1 está Cancelado"), pedido.getCliente().getMensagens());
    }

    @Test
    void naoAvisaQuandoAOperacaoNaoEPermitida() {
        Pedido pedido = Fixture.pedidoBalcao();

        assertFalse(pedido.entregar());

        assertTrue(pedido.getCliente().getMensagens().isEmpty());
    }

    @Test
    void outrosInteressadosTambemSaoAvisados() {
        Pedido pedido = Fixture.pedidoBalcao();
        Cliente cozinha = new Cliente("Cozinha");
        pedido.addObserver(cozinha);

        pedido.preparar();

        assertEquals(List.of("Cozinha: seu pedido #1 está Em preparo"), cozinha.getMensagens());
    }

    @Test
    void quemDeixouDeObservarNaoERecebeMais() {
        Pedido pedido = Fixture.pedidoBalcao();
        pedido.deleteObserver(pedido.getCliente());

        pedido.preparar();

        assertTrue(pedido.getCliente().getMensagens().isEmpty());
    }
}
