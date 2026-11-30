package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

class CaixaTest {

    @BeforeEach
    void setUp() {
        Caixa.getInstance().limpar();
    }

    @Test
    void sempreRetornaAMesmaInstancia() {
        assertSame(Caixa.getInstance(), Caixa.getInstance());
    }

    @Test
    void construtorEPrivado() throws Exception {
        Constructor<Caixa> construtor = Caixa.class.getDeclaredConstructor();

        assertTrue(Modifier.isPrivate(construtor.getModifiers()));
    }

    @Test
    void registraOsValoresRecebidos() {
        Caixa.getInstance().registrar(50.0f);
        Caixa.getInstance().registrar(25.0f);

        assertEquals(75.0f, Caixa.getInstance().getTotal());
        assertEquals(2, Caixa.getInstance().getQuantidade());
    }

    @Test
    void oValorFicaGuardadoEntreChamadasDeGetInstance() {
        Caixa.getInstance().registrar(10.0f);

        assertEquals(10.0f, Caixa.getInstance().getTotal());
    }
}
