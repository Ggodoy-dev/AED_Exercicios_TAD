import pilha.Pilha;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Lista lista = new Lista();
        Pilha pilha = new Pilha();
        Fila fila = new Fila();

        int opc;
        do {
            System.out.println("""
                    === MENU - TDA (simples) ===
                    1 - Inserir na Lista
                    2 - Mostrar Lista
                    3 - Empilhar (Pilha)
                    4 - Desempilhar (Pilha)
                    5 - Mostrar Pilha
                    6 - Enfileirar (Fila)
                    7 - Desenfileirar (Fila)
                    8 - Mostrar Fila
                    0 - Sair
                    """);
            System.out.print("Escolha: ");

            String linha = sc.nextLine();
            try {
                opc = Integer.parseInt(linha.trim());
            } catch (Exception e) {
                opc = -1;
            }

            switch (opc) {
                case 1 -> {
                    System.out.print("Valor para inserir na lista: ");
                    try {
                        int v = Integer.parseInt(sc.nextLine());
                        lista.inserir(v);
                    } catch (Exception e) {
                        System.out.println("Entrada inválida.");
                    }
                }
                case 2 -> lista.mostrar();
                case 3 -> {
                    System.out.print("Valor para empilhar: ");
                    try {
                        int v = Integer.parseInt(sc.nextLine());
                        pilha.empilhar(v);
                    } catch (Exception e) {
                        System.out.println("Entrada inválida.");
                    }
                }
                case 4 -> {
                    Integer d = pilha.desempilhar();
                    if (d != null) System.out.println("Desempilhado: " + d);
                }
                case 5 -> pilha.mostrar();
                case 6 -> {
                    System.out.print("Valor para enfileirar: ");
                    try {
                        int v = Integer.parseInt(sc.nextLine());
                        fila.enfileirar(v);
                    } catch (Exception e) {
                        System.out.println("Entrada inválida.");
                    }
                }
                case 7 -> {
                    Integer q = fila.desenfileirar();
                    if (q != null) System.out.println("Desenfileirado: " + q);
                }
                case 8 -> fila.mostrar();
                case 0 -> System.out.println("Encerrando... até mais!");
                default -> System.out.println("Opção inválida. Tenta de novo.");
            }

        } while (opc != 0);

        sc.close();
    }
}
