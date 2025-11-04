public class Fila {
    public static void main(String[] args) {
        Fila f = new Fila();

        f.enfileirar(10);
        f.enfileirar(20);
        f.enfileirar(30);
        f.mostrar();

        f.desenfileirar();
        f.mostrar();
    }

    private int[] dados = new int[5];
    private int inicio = 0;
    private int fim = 0;
    private int quantidade = 0;

    public boolean enfileirar(int valor) {
        if (quantidade >= dados.length) {
            System.out.println("Fila cheia. Não é possível enfileirar.");
            return false;
        }
        dados[fim] = valor;
        fim = (fim + 1) % dados.length;
        quantidade++;
        System.out.println("Enfileirado: " + valor);
        return true;
    }

    public Integer desenfileirar() {
        if (quantidade == 0) {
            System.out.println("Fila vazia. Nada a desenfileirar.");
            return null;
        }
        int valor = dados[inicio];
        inicio = (inicio + 1) % dados.length;
        quantidade--;
        System.out.println("Desenfileirado: " + valor);
        return valor;
    }

    public void mostrar() {
        System.out.println("Estado da Fila (quantidade=" + quantidade + ", inicio=" + inicio + ", fim=" + fim + "):");
        if (quantidade == 0) {
            System.out.println("[vazia]");
            return;
        }
        System.out.print("frente -> [ ");
        for (int i = 0; i < quantidade; i++) {
            int idx = (inicio + i) % dados.length;
            System.out.print(dados[idx]);
            if (i < quantidade - 1) System.out.print(", ");
        }
        System.out.println(" ] <- fim");
    }

    // Método extra: retorna o tamanho atual
    public int tamanho() {
        return quantidade;
    }
}
