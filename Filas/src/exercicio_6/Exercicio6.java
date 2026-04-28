package exercicio_6;

import java.util.PriorityQueue;
import java.util.Comparator;

public class Exercicio6 {
    public static void main(String[] args) {
        // Menor número = Maior urgência
        PriorityQueue<DocUrgente> filaUrgente = new PriorityQueue<>(Comparator.comparingInt(d -> d.nivelPrioridade));

        filaUrgente.add(new DocUrgente("Relatorio.pdf", 10, 2));
        filaUrgente.add(new DocUrgente("Emergencia.pdf", 2, 1));
        filaUrgente.add(new DocUrgente("Trabalho.docx", 15, 3));
        filaUrgente.add(new DocUrgente("Aviso.txt", 1, 1));

        while (!filaUrgente.isEmpty()) {
            DocUrgente d = filaUrgente.poll();
            System.out.println("Imprimindo: " + d.nome + " | Urgencia: " + d.nivelPrioridade);
        }
    }
}
