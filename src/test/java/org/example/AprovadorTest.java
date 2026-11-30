package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class AprovadorTest {

    Aprovador atendente;

    @BeforeEach
    void setUp() {
        atendente = new AprovadorAtendente(new AprovadorGerente(new AprovadorDono(null)));
    }

    @Test
    void atendenteAprovaAteCincoPorCento() {
        assertEquals("Atendente", atendente.aprovar(5.0f));
    }

    @Test
    void gerenteAprovaAteQuinzePorCento() {
        assertEquals("Gerente", atendente.aprovar(10.0f));
    }

    @Test
    void donoAprovaAteTrintaPorCento() {
        assertEquals("Dono", atendente.aprovar(25.0f));
    }

    @Test
    void ninguemAprovaAcimaDeTrintaPorCento() {
        assertEquals("Sem aprovação", atendente.aprovar(40.0f));
    }

    @Test
    void semProximoNaCadeiaNaoHaAprovacao() {
        assertEquals("Sem aprovação", new AprovadorAtendente(null).aprovar(10.0f));
    }
}
