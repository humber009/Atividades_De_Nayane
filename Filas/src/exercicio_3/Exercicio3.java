package exercicio_3;

import java.util.LinkedList;
import java.util.Queue;

public class Exercicio3 {
    public static void main(String[] args) {
        Queue<ClienteMercado> caixa = new LinkedList<>();

        caixa.add(new ClienteMercado("Carlos", 5));
        caixa.add(new ClienteMercado("Ana", 12));
        caixa.add(new ClienteMercado("Marcos", 2));
        caixa.add(new ClienteMercado("Julia", 25));
        caixa.add(new ClienteMercado("Roberto", 7));

        while (!caixa.isEmpty()) {
            ClienteMercado atual = caixa.poll();
            System.out.println("Atendendo cliente: " + atual.nome);
            System.out.println("Clientes restantes na fila: " + caixa.size());
            System.out.println("---------------------------");
        }
    }
}
