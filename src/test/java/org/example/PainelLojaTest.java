package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class PainelLojaTest {

    PainelLoja painel;
    Loja loja;

    @BeforeEach
    void setUp() {
        painel = new PainelLoja();
        loja = new Loja();
    }

    @Test
    void lojaComecaFechada() {
        assertFalse(loja.isAberta());
    }

    @Test
    void comandoAbreALoja() {
        painel.executar(new AbrirLojaComando(loja));

        assertTrue(loja.isAberta());
    }

    @Test
    void comandoFechaALoja() {
        painel.executar(new AbrirLojaComando(loja));
        painel.executar(new FecharLojaComando(loja));

        assertFalse(loja.isAberta());
    }

    @Test
    void desfazerOFechamentoReabreALoja() {
        painel.executar(new AbrirLojaComando(loja));
        painel.executar(new FecharLojaComando(loja));

        painel.desfazerUltimo();

        assertTrue(loja.isAberta());
    }

    @Test
    void desfazDeTrasParaFrente() {
        painel.executar(new AbrirLojaComando(loja));
        painel.executar(new FecharLojaComando(loja));

        painel.desfazerUltimo();
        painel.desfazerUltimo();

        assertFalse(loja.isAberta());
        assertEquals(0, painel.getQuantidade());
    }

    @Test
    void desfazerSemHistoricoNaoFazNada() {
        painel.desfazerUltimo();

        assertEquals(0, painel.getQuantidade());
    }
}
