package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class AtendimentoTest {

    Atendimento balcao;
    Atendimento delivery;

    @BeforeEach
    void setUp() {
        Caixa.getInstance().limpar();
        balcao = new AtendimentoBalcao();
        delivery = new AtendimentoDelivery();
    }

    @Test
    void balcaoNaoCobraTaxa() {
        assertEquals("Balcao{pedido=1, cliente='Ana', pagamento='Dinheiro', total=40.0}",
                balcao.processar(Fixture.pedidoBalcao()));
    }

    @Test
    void deliveryCobraTaxaDeEntrega() {
        assertEquals("Delivery{pedido=2, cliente='Bruno', pagamento='Dinheiro', total=45.0}",
                delivery.processar(Fixture.pedidoDelivery()));
    }


    @Test
    void aplicaODescontoDoPedido() {
        Pedido pedido = Fixture.pedidoBalcao();
        pedido.setDescontoPercentual(10.0f);

        assertEquals("Balcao{pedido=1, cliente='Ana', pagamento='Dinheiro', total=36.0}", balcao.processar(pedido));
    }

    @Test
    void aplicaAFormaDePagamentoEscolhida() {
        Pedido pix = Fixture.pedidoBalcao();
        pix.setFormaPagamento("Pix");
        Pedido cartao = Fixture.pedidoBalcao();
        cartao.setFormaPagamento("Cartao");

        assertEquals("Balcao{pedido=1, cliente='Ana', pagamento='Pix', total=36.0}", balcao.processar(pix));
        assertEquals("Balcao{pedido=1, cliente='Ana', pagamento='Cartão', total=42.0}", balcao.processar(cartao));
    }

    @Test
    void registraOTotalNoCaixa() {
        balcao.processar(Fixture.pedidoBalcao());
        delivery.processar(Fixture.pedidoDelivery());

        assertEquals(85.0f, Caixa.getInstance().getTotal());
        assertEquals(2, Caixa.getInstance().getQuantidade());
    }

    @Test
    void confirmaOPedidoEAvisaOCliente() {
        Pedido pedido = Fixture.pedidoBalcao();

        balcao.processar(pedido);

        assertEquals(List.of("Ana: seu pedido #1 está Recebido"), pedido.getCliente().getMensagens());
    }

    @Test
    void deliveryExigeEndereco() {
        try {
            delivery.processar(Fixture.pedidoBalcao());
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Endereço obrigatório para delivery", e.getMessage());
        }
    }

    @Test
    void formaDePagamentoInexistenteNaoRegistraNoCaixa() {
        Pedido pedido = Fixture.pedidoBalcao();
        pedido.setFormaPagamento("Bitcoin");

        try {
            balcao.processar(pedido);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals(0, Caixa.getInstance().getQuantidade());
        }
    }
}
