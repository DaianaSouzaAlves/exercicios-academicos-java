package estrutura_dados.fila;

public class Fifo {

    private int[] fila;
    private int comeco;
    private int fim;

    public Fifo() {

        fila = new int[10];

        comeco = -1;
        fim = -1;
    }

    // Reinicia a fila
    public void limpar() {

        fila = new int[10];

        comeco = -1;
        fim = -1;
    }

    // Inserir elemento
    public boolean enqueue(int valor) {

        int proximaPosicao = (fim + 1) % fila.length;

        if (proximaPosicao != comeco) {

            fim = proximaPosicao;

            fila[fim] = valor;

            if (comeco < 0) {
                comeco = 0;
            }

            return true;
        }

        return false;
    }

    // Remover elemento
    public int dequeue() {

        int valorRemovido = fila[comeco];

        fila[comeco] = 0;

        comeco++;

        if (comeco >= fila.length) {
            comeco = 0;
        }

        return valorRemovido;
    }

    // Mostrar fila
    public void mostrarTudo() {

        if (estaVazia()) {
            System.out.println("Fila vazia.");
            return;
        }

        System.out.println("\n=== FILA ===");

        for (int i = 0; i < fila.length; i++) {
            System.out.println(i + " -> " + fila[i]);
        }

        System.out.println("==============\n");
    }

    // Mostrar primeiro elemento
    public int buscarCabeca() {

        return fila[comeco];
    }

    public int medirEspaco() {

        if (estaVazia()) {
            return fila.length;
        }

        int quantidade;

        if (comeco > fim) {
            quantidade = comeco - fim;
        } else {
            quantidade = fim - comeco;
        }

        quantidade++;

        return fila.length - quantidade;
    }

    public boolean estaVazia() {

        return comeco < 0;
    }
}