package org.example;

public class Loja {

    private boolean aberta;

    public boolean isAberta() {
        return aberta;
    }

    public void abrir() {
        this.aberta = true;
    }

    public void fechar() {
        this.aberta = false;
    }
}
