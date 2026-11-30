package org.example;

import java.util.ArrayList;
import java.util.List;

public class PainelLoja {

    private List<Comando> comandos = new ArrayList<Comando>();

    public void executar(Comando comando) {
        comandos.add(comando);
        comando.executar();
    }

    public void desfazerUltimo() {
        if (!comandos.isEmpty()) {
            Comando ultimo = comandos.remove(comandos.size() - 1);
            ultimo.cancelar();
        }
    }

    public int getQuantidade() {
        return comandos.size();
    }
}
