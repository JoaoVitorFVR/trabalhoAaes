package org.example;

public class Lanchonete {

    private Loja loja;
    private Aprovador aprovador;

    public Lanchonete(Loja loja) {
        this.loja = loja;
        this.aprovador = new AprovadorAtendente(new AprovadorGerente(new AprovadorDono(null)));
    }

    public String finalizarPedido(Pedido pedido) {
        if (!loja.isAberta()) {
            throw new IllegalStateException("Loja fechada");
        }
        if (pedido.getDescontoPercentual() > 0) {
            String aprovacao = aprovador.aprovar(pedido.getDescontoPercentual());
            if (aprovacao.equals("Sem aprovação")) {
                throw new IllegalArgumentException("Desconto não aprovado");
            }
        }
        Atendimento atendimento;
        if (pedido.isDelivery()) {
            atendimento = new AtendimentoDelivery();
        } else {
            atendimento = new AtendimentoBalcao();
        }
        return atendimento.processar(pedido);
    }
}
