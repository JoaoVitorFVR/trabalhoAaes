package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class FormaPagamentoTest {


    @Test
    void pixDaDezPorCentoDeDesconto() {
        FormaPagamento pix = new Pix();

        assertEquals(90.0f, pix.calcular(100.0f));
        assertEquals("Pix", pix.getNome());
    }

    @Test
    void cartaoCobraCincoPorCentoDeTaxa() {
        FormaPagamento cartao = new Cartao();

        assertEquals(105.0f, cartao.calcular(100.0f));
        assertEquals("Cartão", cartao.getNome());
    }

    @Test
    void dinheiroNaoAlteraOValor() {
        FormaPagamento dinheiro = new Dinheiro();

        assertEquals(100.0f, dinheiro.calcular(100.0f));
        assertEquals("Dinheiro", dinheiro.getNome());
    }


    @Test
    void fabricaCriaPix() {
        assertTrue(FormaPagamentoFactory.criar("Pix") instanceof Pix);
    }

    @Test
    void fabricaCriaCartao() {
        assertTrue(FormaPagamentoFactory.criar("Cartao") instanceof Cartao);
    }

    @Test
    void fabricaCriaDinheiro() {
        assertTrue(FormaPagamentoFactory.criar("Dinheiro") instanceof Dinheiro);
    }

    @Test
    void fabricaRejeitaFormaInexistente() {
        try {
            FormaPagamentoFactory.criar("Bitcoin");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Forma de pagamento inexistente", e.getMessage());
        }
    }
}
