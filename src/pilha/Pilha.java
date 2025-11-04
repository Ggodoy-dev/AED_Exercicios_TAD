package pilha;

public class Pilha {
    private int[] dados = new int[5];
    private int topo = -1; // -1 significa vazia

    public boolean empilhar(int valor) {
        if (topo >= dados.length - 1) {
            System.out.println("Pilha cheia. Não é possível empilhar.");
            return false;
        }
        dados[++topo] = valor;
        System.out.println("Empilhado: " + valor);
        return true;
    }

    public Integer desempilhar() {
        if (topo < 0) {
            System.out.println("Pilha vazia. Nada a desempilhar.");
            return null;
        }
        int valor = dados[topo--];
        System.out.println("Desempilhado: " + valor);
        return valor;
    }

    public void mostrar() {
        System.out.println("Estado da Pilha (topo=" + topo + "):");
        if (topo < 0) {
            System.out.println("[vazia]");
            return;
        }
        System.out.print("topo -> [ ");
        for (int i = topo; i >= 0; i--) {
            System.out.print(dados[i]);
            if (i > 0) System.out.print(", ");
        }
        System.out.println(" ]");
    }

    public Integer topo() {
        if (topo < 0) return null;
        return dados[topo];
    }

    // 👇 Método principal pra testar direto daqui
    public static void main(String[] args) {
        Pilha p = new Pilha();

        p.empilhar(10);
        p.empilhar(20);
        p.empilhar(30);
        p.mostrar();

        p.desempilhar();
        p.mostrar();

        System.out.println("Topo atual: " + p.topo());
    }
}
