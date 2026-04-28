package exercicio_9;


import java.util.PriorityQueue;
import java.util.Comparator;

public class Exercicio9 {
    public static void main(String[] args) {
        PriorityQueue<Tarefa> tarefas = new PriorityQueue<>(Comparator.comparingInt(t -> t.prioridade));

        tarefas.add(new Tarefa("Backup_Sistema", 2));
        tarefas.add(new Tarefa("Limpeza_Cache", 3));
        tarefas.add(new Tarefa("Update_Seguranca", 1));

        while (!tarefas.isEmpty()) {
            System.out.println("Fila antes da execucao: " + tarefas);
            Tarefa t = tarefas.poll();
            System.out.println("Executando tarefa mais prioritaria: " + t.nome);
            System.out.println("Fila apos execucao: " + tarefas);
            System.out.println("---------------------------");
        }
    }
}
