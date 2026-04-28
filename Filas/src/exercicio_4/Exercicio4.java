package exercicio_4;

import java.util.LinkedList;
import java.util.Queue;

public class Exercicio4 {
    public static void main(String[] args) {
        Queue<Pessoa> prioritarios = new LinkedList<>();
        Queue<Pessoa> normais = new LinkedList<>();

        prioritarios.add(new Pessoa("P1", "prioritaria"));
        prioritarios.add(new Pessoa("P2", "prioritaria"));
        prioritarios.add(new Pessoa("P3", "prioritaria"));
        prioritarios.add(new Pessoa("P4", "prioritaria"));
        normais.add(new Pessoa("N1", "normal"));
        normais.add(new Pessoa("N2", "normal"));

        int contPrioridade = 0;

        System.out.println("Ordem de atendimento:");
        while (!prioritarios.isEmpty() || !normais.isEmpty()) {
            if (!prioritarios.isEmpty() && contPrioridade < 3) {
                System.out.println("Atendendo: " + prioritarios.poll().nome + " (Prioritaria)");
                contPrioridade++;
            } else if (!normais.isEmpty()) {
                System.out.println("Atendendo: " + normais.poll().nome + " (Normal)");
                contPrioridade = 0;
            } else if (!prioritarios.isEmpty()) {
                System.out.println("Atendendo: " + prioritarios.poll().nome + " (Prioritaria)");
            }
        }
    }
}
