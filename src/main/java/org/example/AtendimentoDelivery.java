package org.example;

public class AtendimentoDelivery extends Atendimento {

    protected void validar(Pedido pedido) {
        super.validar(pedido);
        if (!pedido.isDelivery()) {
            throw new IllegalArgumentException("Endereço obrigatório para delivery");
        }
    }

    // taxa de entrega
    protected float calcularTaxa() {
        return 5.0f;
    }

    protected String getTipo() {
        return "Delivery";
    }
}
