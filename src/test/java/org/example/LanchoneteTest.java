package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class LanchoneteTest {

    Loja loja;
    Lanchonete lanchonete;

    @BeforeEach
    void setUp() {
        Caixa.getInstance().limpar();
        loja = new Loja();
        loja.abrir();
        lanchonete = new Lanchonete(loja);
    }

    @Test
    void finalizaPedidoNoBalcao() {
        String recibo = lanchonete.finalizarPedido(Fixture.pedidoBalcao());

        assertEquals("Balcao{pedido=1, cliente='Ana', pagamento='Dinheiro', total=40.0}", recibo);
    }

    @Test
    void escolheDeliveryQuandoTemEndereco() {
        String recibo = lanchonete.finalizarPedido(Fixture.pedidoDelivery());

        assertEquals("Delivery{pedido=2, cliente='Bruno', pagamento='Dinheiro', total=45.0}", recibo);
    }

    @Test
    void naoFinalizaComALojaFechada() {
        loja.fechar();

        try {
            lanchonete.finalizarPedido(Fixture.pedidoBalcao());
            fail();
        } catch (IllegalStateException e) {
            assertEquals("Loja fechada", e.getMessage());
            assertEquals(0, Caixa.getInstance().getQuantidade());
        }
    }

    @Test
    void atendenteAprovaDescontoPequeno() {
        Pedido pedido = Fixture.pedidoBalcao();
        pedido.setDescontoPercentual(5.0f);

        assertEquals("Balcao{pedido=1, cliente='Ana', pagamento='Dinheiro', total=38.0}", lanchonete.finalizarPedido(pedido));
    }

    @Test
    void gerenteAprovaDescontoMedio() {
        Pedido pedido = Fixture.pedidoBalcao();
        pedido.setDescontoPercentual(10.0f);

        assertEquals("Balcao{pedido=1, cliente='Ana', pagamento='Dinheiro', total=36.0}", lanchonete.finalizarPedido(pedido));
    }

    @Test
    void donoAprovaDescontoGrande() {
        Pedido pedido = Fixture.pedidoBalcao();
        pedido.setDescontoPercentual(25.0f);

        assertEquals("Balcao{pedido=1, cliente='Ana', pagamento='Dinheiro', total=30.0}", lanchonete.finalizarPedido(pedido));
    }

    @Test
    void naoFinalizaComDescontoNaoAprovado() {
        Pedido pedido = Fixture.pedidoBalcao();
        pedido.setDescontoPercentual(40.0f);

        try {
            lanchonete.finalizarPedido(pedido);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Desconto não aprovado", e.getMessage());
            assertEquals(0, Caixa.getInstance().getQuantidade());
            assertTrue(pedido.getCliente().getMensagens().isEmpty());
        }
    }

    @Test
    void lojaReabertaPeloPainelVoltaAFinalizarPedidos() {
        PainelLoja painel = new PainelLoja();
        painel.executar(new FecharLojaComando(loja));
        painel.desfazerUltimo();

        assertEquals("Balcao{pedido=1, cliente='Ana', pagamento='Dinheiro', total=40.0}",
                lanchonete.finalizarPedido(Fixture.pedidoBalcao()));
    }
}
