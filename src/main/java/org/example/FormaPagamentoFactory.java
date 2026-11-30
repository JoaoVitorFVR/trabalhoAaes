package org.example;

public class FormaPagamentoFactory {

    public static FormaPagamento criar(String tipo) {
        if ("Pix".equals(tipo)) {
            return new Pix();
        }
        if ("Cartao".equals(tipo)) {
            return new Cartao();
        }
        if ("Dinheiro".equals(tipo)) {
            return new Dinheiro();
        }
        throw new IllegalArgumentException("Forma de pagamento inexistente");
    }
}
