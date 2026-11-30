package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class ProdutoTest {

    private Combo criarComboLanche() {
        Combo combo = new Combo("Combo Lanche");
        combo.addProduto(new Item("Hamburguer", 25.0f));
        combo.addProduto(new Item("Batata", 10.0f));
        combo.addProduto(new Item("Refrigerante", 5.0f));
        return combo;
    }


    @Test
    void itemTemDescricaoEPreco() {
        Produto hamburguer = new Item("Hamburguer", 25.0f);

        assertEquals("Hamburguer", hamburguer.getDescricao());
        assertEquals(25.0f, hamburguer.getPreco());
    }

    @Test
    void comboSomaOPrecoDosItens() {
        assertEquals(40.0f, criarComboLanche().getPreco());
    }

    @Test
    void comboPodeTerOutroComboDentro() {
        Combo familia = new Combo("Combo Família");
        familia.addProduto(criarComboLanche());
        familia.addProduto(new Item("Sorvete", 10.0f));

        assertEquals(50.0f, familia.getPreco());
    }

    @Test
    void comboVazioCustaZero() {
        assertEquals(0.0f, new Combo("Vazio").getPreco());
    }

    @Test
    void queijoExtraAumentaOPrecoEMudaADescricao() {
        Produto produto = new QueijoExtra(new Item("Hamburguer", 25.0f));

        assertEquals("Hamburguer + Queijo Extra", produto.getDescricao());
        assertEquals(28.0f, produto.getPreco());
    }

    @Test
    void adicionaisPodemSerEmpilhados() {
        Produto produto = new Bacon(new QueijoExtra(new Item("Hamburguer", 25.0f)));

        assertEquals("Hamburguer + Queijo Extra + Bacon", produto.getDescricao());
        assertEquals(33.0f, produto.getPreco());
    }

    @Test
    void adicionalFuncionaEmUmComboInteiro() {
        Produto produto = new QueijoExtra(criarComboLanche());

        assertEquals("Combo Lanche + Queijo Extra", produto.getDescricao());
        assertEquals(43.0f, produto.getPreco());
    }
}
