package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class PedidoIteratorTest {

    @Test
    void percorreOsItensComForEach() {
        List<String> nomes = new ArrayList<String>();
        for (Produto produto : Fixture.pedidoBalcao()) {
            nomes.add(produto.getDescricao());
        }

        assertEquals(List.of("Hamburguer", "Batata", "Refrigerante"), nomes);
    }

    @Test
    void percorreComIteratorExplicito() {
        Iterator<Produto> iterator = Fixture.pedidoBalcao().iterator();

        assertTrue(iterator.hasNext());
        assertEquals("Hamburguer", iterator.next().getDescricao());
    }

    @Test
    void somaOSubtotalPercorrendoOsItens() {
        assertEquals(40.0f, Fixture.pedidoBalcao().calcularSubtotal());
    }

    @Test
    void naoTemProximoDepoisDoUltimoItem() {
        Iterator<Produto> iterator = Fixture.pedidoBalcao().iterator();
        iterator.next();
        iterator.next();
        iterator.next();

        assertFalse(iterator.hasNext());
    }
}
