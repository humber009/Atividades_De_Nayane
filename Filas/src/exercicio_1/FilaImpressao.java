package exercicio_1;

import java.util.LinkedList;
import java.util.Queue;

public class FilaImpressao {
    public static void main(String[] args) {
        Queue<Documento> fila = new LinkedList<>();

        fila.add(new Documento("Relatorio.pdf", 10));
        fila.add(new Documento("Foto.jpg", 1));
        fila.add(new Documento("Trabalho.docx", 15));
        fila.add(new Documento("Contrato.pdf", 5));
        fila.add(new Documento("Planilha.xlsx", 8));

        System.out.println("Iniciando impressão...");
        while (!fila.isEmpty()) {
            Documento atual = fila.poll(); // Remove e retorna o primeiro
            System.out.println("Imprimindo: " + atual.nome + " (" + atual.paginas + " páginas)");
        }
    }
}
