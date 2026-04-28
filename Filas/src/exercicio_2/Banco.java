package exercicio_2;

import java.util.LinkedList;
import java.util.Queue;

public class Banco {
    public static void main(String[] args) {
        Queue<Cliente> fila = new LinkedList<>();

        for (int i = 1; i <= 6; i++) {
            fila.add(new Cliente("Cliente " + i, i + 100));
        }

        while (!fila.isEmpty()) {
            Cliente atendido = fila.poll();
            System.out.println("Chamando senha: " + atendido.senha + " (Sr(a). " + atendido.nome + ")");
        }
        System.out.println("Fila vazia.");
    }
}