package org.example;

public class FecharLojaComando implements Comando {

    private Loja loja;

    public FecharLojaComando(Loja loja) {
        this.loja = loja;
    }

    public void executar() {
        loja.fechar();
    }

    public void cancelar() {
        loja.abrir();
    }
}
