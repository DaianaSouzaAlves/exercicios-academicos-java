package estrutura_dados.arvore;

public class Nodo {

    int dado;

    Nodo filhoEsq;
    Nodo filhoDir;

    public Nodo(int dado) {

        this.dado = dado;

        filhoEsq = null;
        filhoDir = null;
    }
}
