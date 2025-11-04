public class Main {
    public static void main(String[] args) {
        Lista lista = new Lista();

        lista.inserir(10);
        lista.inserir(20);
        lista.mostrar();

        lista.limpar();
        lista.mostrar();
    }
}

class Lista {
    private int[] dados = new int[5];
    private int tamanho = 0;

    // Insere no final se houver espaço
    public boolean inserir(int valor) {
        if (tamanho >= dados.length) {
            System.out.println("Lista cheia. Não é possível inserir.");
            return false;
        }
        dados[tamanho++] = valor;
        System.out.println("Inserido " + valor + " na lista.");
        return true;
    }

    // Mostra os elementos da lista
    public void mostrar() {
        System.out.println("Estado da Lista (tamanho=" + tamanho + "):");
        if (tamanho == 0) {
            System.out.println("[vazia]");
            return;
        }
        System.out.print("[ ");
        for (int i = 0; i < tamanho; i++) {
            System.out.print(dados[i]);
            if (i < tamanho - 1) System.out.print(", ");
        }
        System.out.println(" ]");
    }

    // Método extra útil (não solicitado, mas ajuda em testes)
    public void limpar() {
        tamanho = 0;
        System.out.println("Lista limpa.");
    }
}
