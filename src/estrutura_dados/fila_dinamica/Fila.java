package estrutura_dados.fila_dinamica;

public class Fila {

    private Nodo comeco;
    private Nodo fim;

    // Fila começa vazia
    public Fila() {

        comeco = null;
        fim = null;
    }

    // Inserir no final
    public boolean inserir(int matricula, int idade) {

        Nodo novo = new Nodo(matricula, idade);

        if (comeco == null) {

            comeco = novo;
            fim = novo;

        } else {

            novo.anterior = fim;

            fim.seguinte = novo;

            fim = novo;
        }

        return true;
    }

    // Retirar do começo
    public int retirar() {

        if (estaVazia()) {
            return -1;
        }

        int matricula = comeco.matricula;

        comeco = comeco.seguinte;

        if (comeco == null) {

            fim = null;

        } else {

            comeco.anterior = null;
        }

        return matricula;
    }

    // Mostrar elementos
    public void mostrar() {

        if (estaVazia()) {

            System.out.println("Fila vazia.");
            return;
        }

        Nodo aux = comeco;

        System.out.println("\n=== FILA ===");

        while (aux != null) {

            System.out.println(
                    "Matricula: " + aux.matricula +
                            " | Idade: " + aux.idade
            );

            aux = aux.seguinte;
        }

        System.out.println("==============\n");
    }

    // Mostrar invertido
    public void mostrarInvertido() {

        if (estaVazia()) {

            System.out.println("Fila vazia.");
            return;
        }

        Nodo aux = fim;

        System.out.println("\n=== FILA INVERTIDA ===");

        while (aux != null) {

            System.out.println(
                    "Matricula: " + aux.matricula +
                            " | Idade: " + aux.idade
            );

            aux = aux.anterior;
        }

        System.out.println("=======================\n");
    }

    // Mostrar primeiro elemento
    public int buscarCabeca() {

        if (estaVazia()) {
            return -1;
        }

        return comeco.matricula;
    }

    // Média das idades
    public double mediaIdade() {

        if (estaVazia()) {
            return 0;
        }

        Nodo aux = comeco;

        int soma = 0;
        int quantidade = 0;

        while (aux != null) {

            soma += aux.idade;

            quantidade++;

            aux = aux.seguinte;
        }

        return (double) soma / quantidade;
    }

    // Procurar matrícula
    public int procurar(int matricula) {

        Nodo aux = comeco;

        while (aux != null) {

            if (aux.matricula == matricula) {
                return aux.idade;
            }

            aux = aux.seguinte;
        }

        return -1;
    }

    // Limpar fila
    public void limpar() {

        comeco = null;
        fim = null;
    }

    public boolean estaVazia() {

        return comeco == null;
    }
}
