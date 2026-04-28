package exercicio_8;

import java.util.LinkedList;
import java.util.Queue;

public class Exercicio8 {
    public static void main(String[] args) {
        Queue<Processo> processador = new LinkedList<>();

        processador.add(new Processo("PROC_001", 150));
        processador.add(new Processo("PROC_002", 300));
        processador.add(new Processo("PROC_003", 50));

        while (!processador.isEmpty()) {
            Processo p = processador.poll();
            System.out.println("Executando processo: " + p.id + " | Tempo estimado: " + p.tempoExecucao + "ms");
            System.out.println("Processo finalizado e removido da fila.");
        }
    }
}
