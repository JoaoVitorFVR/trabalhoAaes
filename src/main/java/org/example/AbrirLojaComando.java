package org.example;

public class AbrirLojaComando implements Comando {

    private Loja loja;

    public AbrirLojaComando(Loja loja) {
        this.loja = loja;
    }

    public void executar() {
        loja.abrir();
    }

    public void cancelar() {
        loja.fechar();
    }
}
