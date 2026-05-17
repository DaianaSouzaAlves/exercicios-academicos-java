package estrutura_dados.floyd_warshall;

/*
 * Desenvolver um sistema em Java utilizando grafos
 * para representar pontos da cidade de Brusque e calcular
 * o menor caminho entre todos os vértices utilizando
 * o algoritmo de Floyd-Warshall.
 */

public class UsaGrafoFloyd {

    public static void main(String[] args) {

        GrafoFloyd grafo = new GrafoFloyd();

        grafo.preencher();

        grafo.mostrarMatrizInicial();

        grafo.calcular();

        grafo.mostrarResultadoFinal();
    }
}
