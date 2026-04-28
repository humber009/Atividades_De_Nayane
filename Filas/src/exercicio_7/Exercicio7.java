package exercicio_7;

import java.util.LinkedList;
import java.util.Queue;

public class Exercicio7 {
    public static void main(String[] args) {
        Queue<Chamada> central = new LinkedList<>();

        central.add(new Chamada("Sra. Silva", "Suporte Tecnico"));
        central.add(new Chamada("Sr. Roberto", "Financeiro"));
        central.add(new Chamada("Mariana", "Vendas"));

        while (!central.isEmpty()) {
            Chamada atual = central.poll();
            System.out.println("Chamada atual: " + atual.nome + " | Assunto: " + atual.assunto);
            System.out.println("Chamadas aguardando: " + central.size());
            System.out.println("---------------------------");
        }
    }
}