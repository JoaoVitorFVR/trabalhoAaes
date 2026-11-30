package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class CenarioCompletoTest {

    @BeforeEach
    void setUp() {
        Caixa.getInstance().limpar();
    }

    @Test
    void anaFazUmPedidoDeliveryEAcompanhaAteAEntrega() {
        Loja loja = new Loja();
        PainelLoja painel = new PainelLoja();
        painel.executar(new AbrirLojaComando(loja));

        Produto hamburguer = new QueijoExtra(new Item("Hamburguer", 25.0f));

        Cliente ana = new Cliente("Ana");
        Pedido pedido = new PedidoBuilder()
                .setNumero(1)
                .setCliente(ana)
                .addItem(hamburguer)
                .addItem(new Item("Batata", 10.0f))
                .addItem(new Item("Milkshake", 7.0f))
                .setEndereco("Rua das Flores, 10")
                .setFormaPagamento("Pix")
                .build();

        Lanchonete lanchonete = new Lanchonete(loja);
        String recibo = lanchonete.finalizarPedido(pedido);

        assertEquals("Delivery{pedido=1, cliente='Ana', pagamento='Pix', total=45.0}", recibo);
        assertEquals(45.0f, Caixa.getInstance().getTotal());


        assertTrue(pedido.preparar());
        assertTrue(pedido.entregar());
        assertFalse(pedido.cancelar());

        assertEquals(List.of(
                "Ana: seu pedido #1 está Recebido",
                "Ana: seu pedido #1 está Em preparo",
                "Ana: seu pedido #1 está Entregue"), ana.getMensagens());
    }

    @Test
    void comboComDescontoDoGerenteNoBalcao() {
        Loja loja = new Loja();
        loja.abrir();

        Combo combo = new Combo("Combo Lanche");
        combo.addProduto(new Item("Hamburguer", 25.0f));
        combo.addProduto(new Item("Batata", 10.0f));
        combo.addProduto(new Item("Refrigerante", 5.0f));

        Pedido pedido = new PedidoBuilder()
                .setNumero(2)
                .setCliente(new Cliente("Bruno"))
                .addItem(combo)
                .setDescontoPercentual(10.0f)
                .build();

        assertEquals("Balcao{pedido=2, cliente='Bruno', pagamento='Dinheiro', total=36.0}",
                new Lanchonete(loja).finalizarPedido(pedido));
    }
}
