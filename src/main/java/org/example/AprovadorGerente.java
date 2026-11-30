package org.example;

public class AprovadorGerente extends Aprovador {

    public AprovadorGerente(Aprovador proximo) {
        super(15.0f, proximo);
    }

    public String getCargo() {
        return "Gerente";
    }
}
