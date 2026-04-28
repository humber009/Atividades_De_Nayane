class Pilha {

    private String[] elementos;
    private int tamanho;

    public Pilha(int capacidade) {
        this.elementos = new String[capacidade];
        this.tamanho = 0;
    }

    public void empilha(String elemento) {
        if (this.tamanho < this.elementos.length) {
            this.elementos[this.tamanho] = elemento;
            this.tamanho++;
        }
    }

    public String desempilha() {
        if (this.estaVazia()) {
            return null;
        }
        String elementoRemovido = this.elementos[this.tamanho - 1];
        this.tamanho--;
        return elementoRemovido;
    }

    public String topo() {
        if (this.estaVazia()) {
            return null;
        }
        return this.elementos[this.tamanho - 1];
    }

    public boolean estaVazia() {
        return this.tamanho == 0;
    }

    public int tamanho() {
        return this.tamanho;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("[");
        for (int i = 0; i < this.tamanho; i++) {
            s.append(this.elementos[i]);
            if (i < this.tamanho - 1) {
                s.append(", ");
            }
        }
        s.append("]");
        return s.toString();
    }
}

