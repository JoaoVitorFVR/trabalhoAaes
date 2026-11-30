package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

final class Fixture {

    private Fixture() {
    }

    static Pedido pedidoBalcao() {
        return new PedidoBuilder()
                .setNumero(1)
                .setCliente(new Cliente("Ana"))
                .addItem(new Item("Hamburguer", 25.0f))
                .addItem(new Item("Batata", 10.0f))
                .addItem(new Item("Refrigerante", 5.0f))
                .build();
    }

    static Pedido pedidoDelivery() {
        return new PedidoBuilder()
                .setNumero(2)
                .setCliente(new Cliente("Bruno"))
                .addItem(new Item("Hamburguer", 25.0f))
                .addItem(new Item("Batata", 10.0f))
                .addItem(new Item("Refrigerante", 5.0f))
                .setEndereco("Rua das Flores, 10")
                .build();
    }
}
