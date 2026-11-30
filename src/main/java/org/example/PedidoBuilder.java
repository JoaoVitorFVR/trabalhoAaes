package org.example;

import java.util.ArrayList;
import java.util.List;

public class PedidoBuilder {

    private int numero;
    private Cliente cliente;
    private List<Produto> itens = new ArrayList<Produto>();
    private String endereco;
    private String formaPagamento = "Dinheiro";
    private float descontoPercentual;

    public PedidoBuilder setNumero(int numero) {
        this.numero = numero;
        return this;
    }

    public PedidoBuilder setCliente(Cliente cliente) {
        this.cliente = cliente;
        return this;
    }

    public PedidoBuilder addItem(Produto produto) {
        this.itens.add(produto);
        return this;
    }

    public PedidoBuilder setEndereco(String endereco) {
        this.endereco = endereco;
        return this;
    }

    public PedidoBuilder setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
        return this;
    }

    public PedidoBuilder setDescontoPercentual(float descontoPercentual) {
        this.descontoPercentual = descontoPercentual;
        return this;
    }

    public Pedido build() {
        if (numero == 0) {
            throw new IllegalArgumentException("Número inválido");
        }
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inválido");
        }
        if (itens.isEmpty()) {
            throw new IllegalArgumentException("Pedido sem itens");
        }
        if (descontoPercentual < 0 || descontoPercentual > 100) {
            throw new IllegalArgumentException("Desconto inválido");
        }
        Pedido pedido = new Pedido(numero, cliente, itens);
        pedido.setEndereco(endereco);
        pedido.setFormaPagamento(formaPagamento);
        pedido.setDescontoPercentual(descontoPercentual);
        return pedido;
    }
}
