package org.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Observable;

public class Pedido extends Observable implements Iterable<Produto> {

    private int numero;
    private Cliente cliente;
    private List<Produto> itens;
    private String endereco;
    private String formaPagamento = "Dinheiro";
    private float descontoPercentual;
    private PedidoEstado estado = PedidoEstadoRecebido.getInstance();

    public Pedido(int numero, Cliente cliente, List<Produto> itens) {
        this.numero = numero;
        this.cliente = cliente;
        this.itens = new ArrayList<Produto>(itens);
        this.addObserver(cliente);
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public boolean isDelivery() {
        return endereco != null;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public float getDescontoPercentual() {
        return descontoPercentual;
    }

    public void setDescontoPercentual(float descontoPercentual) {
        this.descontoPercentual = descontoPercentual;
    }

    // Iterator
    public Iterator<Produto> iterator() {
        return itens.iterator();
    }

    public float calcularSubtotal() {
        float total = 0.0f;
        for (Produto produto : this) {
            total += produto.getPreco();
        }
        return total;
    }

    // Observer: avisa o cliente do estado atual
    public void confirmar() {
        setChanged();
        notifyObservers();
    }

    // State: troca o estado e avisa o cliente
    public void setEstado(PedidoEstado estado) {
        this.estado = estado;
        setChanged();
        notifyObservers();
    }

    public boolean preparar() {
        return estado.preparar(this);
    }

    public boolean entregar() {
        return estado.entregar(this);
    }

    public boolean cancelar() {
        return estado.cancelar(this);
    }

    public String getNomeEstado() {
        return estado.getNome();
    }
}
