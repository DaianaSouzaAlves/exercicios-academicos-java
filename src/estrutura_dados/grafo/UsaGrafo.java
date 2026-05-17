package estrutura_dados.grafo;

/*
 * Exercício: Implementar um grafo utilizando matriz de adjacência em Java,
 * permitindo realizar busca em profundidade e busca em largura.
 */

import javax.swing.JOptionPane;

public class UsaGrafo {

    public static void main(String[] args) {

        String entrada = JOptionPane.showInputDialog(
                "Informe a quantidade de vértices:"
        );

        int tamanho = Integer.parseInt(entrada);

        Grafo grafo = new Grafo(tamanho);

        int opcao;

        do {

            entrada = JOptionPane.showInputDialog(
                    "=== GRAFO ===\n\n" +
                            "1 - Mostrar grafo\n" +
                            "2 - Busca em profundidade\n" +
                            "3 - Busca em largura\n" +
                            "9 - Sair"
            );

            opcao = Integer.parseInt(entrada);

            switch (opcao) {

                case 1:

                    grafo.mostrarGrafo();

                    break;

                case 2:

                    grafo.buscaProfundidade();

                    break;

                case 3:

                    grafo.buscaLargura();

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