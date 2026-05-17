package estrutura_dados.grafo;

import javax.swing.JOptionPane;

public class Grafo {

    private int[][] grafo;

    private int[] pilhaAbertos;
    private int[] pilhaFechados;

    private int topoAbertos;
    private int topoFechados;

    // Criar grafo
    public Grafo(int tamanho) {

        grafo = new int[tamanho][tamanho];

        for (int i = 0; i < tamanho; i++) {

            for (int j = 0; j < tamanho; j++) {

                if (i < j) {

                    String entrada = JOptionPane.showInputDialog(
                            "Existe ligação de " + i + " até " + j + "? (1 = sim / 0 = não)"
                    );

                    grafo[i][j] = Integer.parseInt(entrada);

                } else {

                    grafo[i][j] = 0;
                }
            }
        }

        mostrarGrafo();
    }

    // Mostrar matriz
    public void mostrarGrafo() {

        System.out.println("\n=== MATRIZ DO GRAFO ===");

        for (int i = 0; i < grafo.length; i++) {

            for (int j = 0; j < grafo.length; j++) {

                System.out.print(grafo[i][j] + " ");
            }

            System.out.println();
        }
    }

    // Busca em profundidade
    public void buscaProfundidade() {

        int tamanho = grafo.length;

        pilhaAbertos = new int[tamanho];
        pilhaFechados = new int[tamanho];

        topoAbertos = -1;
        topoFechados = -1;

        topoAbertos++;

        pilhaAbertos[topoAbertos] = 0;

        while (topoAbertos >= 0) {

            int atual = pilhaAbertos[topoAbertos];

            topoAbertos--;

            for (int i = 0; i < tamanho; i++) {

                if (grafo[atual][i] == 1) {

                    if (!temNosAbertos(i) && !temNosFechados(i)) {

                        topoAbertos++;

                        pilhaAbertos[topoAbertos] = i;
                    }
                }
            }

            topoFechados++;

            pilhaFechados[topoFechados] = atual;
        }

        mostrarProfundidade();
    }

    // Busca em largura
    public void buscaLargura() {

        int tamanho = grafo.length;

        int[] fila = new int[tamanho];

        boolean[] visitados = new boolean[tamanho];

        int inicio = 0;
        int fim = 0;

        pilhaFechados = new int[tamanho];

        topoFechados = -1;

        fila[fim] = 0;

        visitados[0] = true;

        fim++;

        while (inicio < fim) {

            int atual = fila[inicio];

            inicio++;

            topoFechados++;

            pilhaFechados[topoFechados] = atual;

            for (int i = 0; i < tamanho; i++) {

                if (grafo[atual][i] == 1 && !visitados[i]) {

                    fila[fim] = i;

                    visitados[i] = true;

                    fim++;
                }
            }
        }

        mostrarLargura();
    }

    // Mostrar DFS
    public void mostrarProfundidade() {

        System.out.println("\n=== BUSCA EM PROFUNDIDADE ===");

        for (int i = 0; i <= topoFechados; i++) {

            System.out.print(pilhaFechados[i] + " ");
        }

        System.out.println();
    }

    // Mostrar BFS
    public void mostrarLargura() {

        System.out.println("\n=== BUSCA EM LARGURA ===");

        for (int i = 0; i <= topoFechados; i++) {

            System.out.print(pilhaFechados[i] + " ");
        }

        System.out.println();
    }

    public boolean temNosAbertos(int valor) {

        for (int i = 0; i <= topoAbertos; i++) {

            if (pilhaAbertos[i] == valor) {

                return true;
            }
        }

        return false;
    }

    public boolean temNosFechados(int valor) {

        for (int i = 0; i <= topoFechados; i++) {

            if (pilhaFechados[i] == valor) {

                return true;
            }
        }

        return false;
    }
}