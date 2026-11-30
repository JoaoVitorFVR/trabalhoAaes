package org.example;

public abstract class Atendimento {

    public String processar(Pedido pedido) {
        validar(pedido);                                                         // 1. valida
        float subtotal = pedido.calcularSubtotal();                              // 2. soma os itens (Iterator)
        float desconto = subtotal * pedido.getDescontoPercentual() / 100;        // 3. aplica o desconto
        float taxa = calcularTaxa();                                             // 4. taxa: muda em cada subclasse
        FormaPagamento forma = FormaPagamentoFactory.criar(pedido.getFormaPagamento()); // 5. Factory Method
        float total = forma.calcular(subtotal - desconto + taxa);                // 6. Strategy
        Caixa.getInstance().registrar(total);                                    // 7. Singleton
        pedido.confirmar();                                                      // 8. Observer
        return gerarRecibo(pedido, forma, total);                                // 9. recibo
    }

    protected void validar(Pedido pedido) {
        if (!pedido.iterator().hasNext()) {
            throw new IllegalArgumentException("Pedido sem itens");
        }
    }

    // passo que muda
    protected abstract float calcularTaxa();

    // gancho (hook): nome que aparece no recibo
    protected String getTipo() {
        return "Atendimento";
    }

    private String gerarRecibo(Pedido pedido, FormaPagamento forma, float total) {
        return getTipo() + "{pedido=" + pedido.getNumero() +
                ", cliente='" + pedido.getCliente().getNome() + "'" +
                ", pagamento='" + forma.getNome() + "'" +
                ", total=" + total + "}";
    }
}
