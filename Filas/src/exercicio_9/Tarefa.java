package exercicio_9;

class Tarefa {
    String nome;
    int prioridade;

    Tarefa(String nome, int prioridade) {
        this.nome = nome;
        this.prioridade = prioridade;
    }

    @Override
    public String toString() {
        return nome + "(Prio:" + prioridade + ")";
    }
}