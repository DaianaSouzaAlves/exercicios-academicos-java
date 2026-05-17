package estrutura_dados.pilha;

public class Pilha {

    private static final int TAMANHO_MAXIMO = 10;

    private int[] dados;
    private int topo;

    // Pilha começa vazia
    public Pilha() {

        dados = new int[TAMANHO_MAXIMO];
        topo = -1;
    }

    // Inserir valor
    public boolean inserir(int valor) {

        if (topo == TAMANHO_MAXIMO - 1) {
            return false;
        }

        topo++;
        dados[topo] = valor;

        return true;
    }

    // Retirar valor do topo
    public int retirar() {

        int valorRemovido = dados[topo];

        topo--;

        return valorRemovido;
    }

    // Mostrar elementos
    public void mostrarTudo() {

        if (estaVazia()) {
            System.out.println("Pilha vazia.");
            return;
        }

        System.out.println("\n=== PILHA ===");

        for (int i = topo; i >= 0; i--) {
            System.out.println(dados[i]);
        }

        System.out.println("=============\n");
    }

    public int mostrarTopo() {

        return dados[topo];
    }

    public int medirEspaco() {

        return TAMANHO_MAXIMO - (topo + 1);
    }

    public boolean estaVazia() {

        return topo == -1;
    }

    // Limpar pilha
    public void limpar() {

        topo = -1;
    }
}