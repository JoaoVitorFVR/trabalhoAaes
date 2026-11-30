package org.example;

public class AprovadorDono extends Aprovador {

    public AprovadorDono(Aprovador proximo) {
        super(30.0f, proximo);
    }

    public String getCargo() {
        return "Dono";
    }
}
