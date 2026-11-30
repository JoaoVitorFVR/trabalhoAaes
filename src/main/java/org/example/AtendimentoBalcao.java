package org.example;

public class AtendimentoBalcao extends Atendimento {

    protected float calcularTaxa() {
        return 0.0f;
    }

    protected String getTipo() {
        return "Balcao";
    }
}
