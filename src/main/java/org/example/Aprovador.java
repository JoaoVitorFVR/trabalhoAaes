package org.example;

public abstract class Aprovador {

    private Aprovador proximo;
    private float limitePercentual;

    protected Aprovador(float limitePercentual, Aprovador proximo) {
        this.limitePercentual = limitePercentual;
        this.proximo = proximo;
    }

    public abstract String getCargo();

    public String aprovar(float percentual) {
        if (percentual <= limitePercentual) {
            return getCargo();
        }
        if (proximo != null) {
            return proximo.aprovar(percentual);
        }
        return "Sem aprovação";
    }
}
