package exercicio_5;

import java.util.PriorityQueue;
import java.util.Comparator;

public class Exercicio5 {
    public static void main(String[] args) {
        PriorityQueue<Paciente> filaPS = new PriorityQueue<>(Comparator.comparingInt(p -> p.prioridade));

        filaPS.add(new Paciente("Joao", 3)); // Baixa
        filaPS.add(new Paciente("Maria", 1)); // Urgente
        filaPS.add(new Paciente("Jose", 2)); // Media
        filaPS.add(new Paciente("Ana", 1)); // Urgente
        filaPS.add(new Paciente("Beto", 3)); // Baixa
        filaPS.add(new Paciente("Carla", 2)); // Media

        System.out.println("Iniciando atendimentos por prioridade:");
        while (!filaPS.isEmpty()) {
            Paciente p = filaPS.poll();
            String status = p.prioridade == 1 ? "Urgente" : (p.prioridade == 2 ? "Media" : "Baixa");
            System.out.println("Atendido: " + p.nome + " | Nivel: " + status);
        }
    }
}