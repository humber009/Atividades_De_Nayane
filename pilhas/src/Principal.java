public class Principal {

    public static void main(String[] args) {
        // EXERCÍCIO 2: Testando a pilha
        System.out.println("--- EXERCÍCIO 2 ---");
        Pilha p2 = new Pilha(5);
        p2.empilha("A");
        p2.empilha("B");
        p2.empilha("C");
        System.out.println("Topo: " + p2.topo());
        System.out.println("Removido: " + p2.desempilha());
        System.out.println("Topo: " + p2.topo());
        System.out.println();

        // EXERCÍCIO 4: Inverter palavra
        System.out.println("--- EXERCÍCIO 4 ---");
        String palavra4 = "hello";
        Pilha p4 = new Pilha(palavra4.length());
        for (int i = 0; i < palavra4.length(); i++) {
            p4.empilha(String.valueOf(palavra4.charAt(i)));
        }
        String invertida4 = "";
        while (!p4.estaVazia()) {
            invertida4 += p4.desempilha();
        }
        System.out.println("Original: " + palavra4);
        System.out.println("Invertida: " + invertida4);
        System.out.println();

        // EXERCÍCIO 5: Palíndromo
        System.out.println("--- EXERCÍCIO 5 ---");
        verificarPalindromo("arara");
        verificarPalindromo("casa");
        System.out.println();

        // EXERCÍCIO 6: Inverter ordem das palavras
        System.out.println("--- EXERCÍCIO 6 ---");
        String frase = "eu gosto de java";
        String[] palavras = frase.split(" ");
        Pilha p6 = new Pilha(palavras.length);
        for (String p : palavras) {
            p6.empilha(p);
        }
        System.out.print("Resultado: ");
        while (!p6.estaVazia()) {
            System.out.print(p6.desempilha() + " ");
        }
        System.out.println("\n");
    }

    public static void verificarPalindromo(String palavra) {
        Pilha p = new Pilha(palavra.length());
        for (int i = 0; i < palavra.length(); i++) {
            p.empilha(String.valueOf(palavra.charAt(i)));
        }
        String invertida = "";
        while (!p.estaVazia()) {
            invertida += p.desempilha();
        }
        if (palavra.equals(invertida)) {
            System.out.println(palavra + " -> É palíndromo");
        } else {
            System.out.println(palavra + " -> Não é palíndromo");
        }
    }
}

