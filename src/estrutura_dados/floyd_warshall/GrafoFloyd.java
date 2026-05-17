package estrutura_dados.floyd_warshall;

public class GrafoFloyd {

    private static final int INFINITO = 999;

    private int[][][] floyd;

    private String[] locais = {
            "UNIFEBE",
            "Centro",
            "Havan",
            "Rodoviaria",
            "Arena Brusque"
    };

    // Inicializar matriz
    public void preencher() {

        floyd = new int[locais.length][locais.length][locais.length];

        int[][] inicio = {

                // UNI  CENTRO HAVAN ROD  ARENA

                {0,    4,     7,    10,   6},   // UNIFEBE
                {4,    0,     3,    5,    2},   // Centro
                {7,    3,     0,    6,    4},   // Havan
                {10,   5,     6,    0,    8},   // Rodoviaria
                {6,    2,     4,    8,    0}    // Arena
        };

        floyd[0] = inicio;
    }

    // Calcular menores caminhos
    public void calcular() {

        for (int k = 1; k < floyd.length; k++) {

            for (int i = 0; i < floyd[k].length; i++) {

                for (int j = 0; j < floyd[k][i].length; j++) {

                    int caminhoAtual = floyd[k - 1][i][j];

                    int novoCaminho =
                            floyd[k - 1][i][k] +
                                    floyd[k - 1][k][j];

                    floyd[k][i][j] =
                            Math.min(caminhoAtual, novoCaminho);
                }
            }
        }
    }

    // Mostrar matriz inicial
    public void mostrarMatrizInicial() {

        System.out.println("\n=== MATRIZ INICIAL ===\n");

        for (int i = 0; i < locais.length; i++) {

            for (int j = 0; j < locais.length; j++) {

                System.out.print(
                        floyd[0][i][j] + "\t"
                );
            }

            System.out.println();
        }
    }

    // Mostrar resultado final
    public void mostrarResultadoFinal() {

        int ultimaCamada = floyd.length - 1;

        System.out.println("\n=== MENORES CAMINHOS ===\n");

        for (int i = 0; i < locais.length; i++) {

            for (int j = 0; j < locais.length; j++) {

                System.out.println(
                        locais[i] +
                                " -> " +
                                locais[j] +
                                " = " +
                                floyd[ultimaCamada][i][j] +
                                " km"
                );
            }

            System.out.println();
        }
    }
}