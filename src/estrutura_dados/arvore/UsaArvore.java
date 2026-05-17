package estrutura_dados.arvore;

/*
 * Exercício: Implementar uma árvore binária em Java,
 * permitindo inserir nós e realizar percursos
 * em pré-ordem, pós-ordem e in-ordem.
 *
 * Conceitos trabalhados: Árvores binárias,
 * recursão, nós, percursos em árvore
 * e Orientação a Objetos.
 */

import javax.swing.JOptionPane;

public class UsaArvore {

    public static void main(String[] args) {

        ArvoreBinaria arvore = new ArvoreBinaria();

        int opcao;

        do {

            String menu = JOptionPane.showInputDialog(
                    "=== ÁRVORE BINÁRIA ===\n\n" +
                            "1 - Construir árvore\n" +
                            "2 - Pré-ordem\n" +
                            "3 - Pós-ordem\n" +
                            "4 - In-ordem\n" +
                            "9 - Sair"
            );

            opcao = Integer.parseInt(menu);

            switch (opcao) {

                case 1:

                    arvore.construir(null, 'r', 0);

                    System.out.println("Árvore construída.");

                    break;

                case 2:

                    System.out.println("\nPré-ordem:");

                    arvore.preOrdem(arvore.getRaiz());

                    System.out.println();

                    break;

                case 3:

                    System.out.println("\nPós-ordem:");

                    arvore.posOrdem(arvore.getRaiz());

                    System.out.println();

                    break;

                case 4:

                    System.out.println("\nIn-ordem:");

                    arvore.inOrdem(arvore.getRaiz());

                    System.out.println();

                    break;

                case 9:

                    System.out.println("Programa encerrado.");

                    break;

                default:

                    System.out.println("Opção inválida.");
            }

        } while (opcao != 9);
    }
}