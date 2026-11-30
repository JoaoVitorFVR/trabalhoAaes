package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;

public class Cliente implements Observer {

    private String nome;
    private List<String> mensagens = new ArrayList<String>();

    public Cliente(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public List<String> getMensagens() {
        return mensagens;
    }

    public void update(Observable observable, Object arg) {
        Pedido pedido = (Pedido) observable;
        mensagens.add(nome + ": seu pedido #" + pedido.getNumero() + " está " + pedido.getNomeEstado());
    }
}
