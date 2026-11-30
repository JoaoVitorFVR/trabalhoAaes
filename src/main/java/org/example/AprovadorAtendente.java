package org.example;

public class AprovadorAtendente extends Aprovador {

    public AprovadorAtendente(Aprovador proximo) {
        super(5.0f, proximo);
    }

    public String getCargo() {
        return "Atendente";
    }
}
