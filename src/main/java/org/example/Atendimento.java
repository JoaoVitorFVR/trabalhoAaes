package org.example;

public abstract class Atendimento {

    public String processar(Pedido pedido) {
        validar(pedido);
        float subtotal = pedido.calcularSubtotal();
        float desconto = subtotal * pedido.getDescontoPercentual() / 100;
        float taxa = calcularTaxa();
        FormaPagamento forma = FormaPagamentoFactory.criar(pedido.getFormaPagamento());
        float total = forma.calcular(subtotal - desconto + taxa);
        Caixa.getInstance().registrar(total);
        pedido.confirmar();
        return gerarRecibo(pedido, forma, total);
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
