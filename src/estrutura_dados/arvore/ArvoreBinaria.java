package estrutura_dados.arvore;

import javax.swing.JOptionPane;

public class ArvoreBinaria {

    private Nodo raiz;

    // Árvore começa vazia
    public ArvoreBinaria() {

        raiz = null;
    }

    public Nodo getRaiz() {

        return raiz;
    }

    // Construir árvore
    public void construir(Nodo pai, char lado, int valorPai) {

        String entrada;
        int valor;

        if (lado == 'r') {

            entrada = JOptionPane.showInputDialog("Informe a raiz:");

        } else if (lado == 'e') {

            entrada = JOptionPane.showInputDialog(
                    "Informe o filho esquerdo de " + valorPai
            );

        } else {

            entrada = JOptionPane.showInputDialog(
                    "Informe o filho direito de " + valorPai
            );
        }

        valor = Integer.parseInt(entrada);

        // 0 significa vazio
        if (valor != 0) {

            Nodo novoNodo = inserir(pai, valor, lado);

            construir(novoNodo, 'e', valor);

            construir(novoNodo, 'd', valor);
        }
    }

    // Inserir nodo
    public Nodo inserir(Nodo atual, int valor, char lado) {

        Nodo novo = new Nodo(valor);

        if (raiz == null) {

            raiz = novo;

        } else {

            if (lado == 'e') {

                atual.filhoEsq = novo;

            } else {

                atual.filhoDir = novo;
            }
        }

        return novo;
    }

    // Pré-ordem
    public void preOrdem(Nodo raiz) {

        if (raiz != null) {

            System.out.print(raiz.dado + " ");

            preOrdem(raiz.filhoEsq);

            preOrdem(raiz.filhoDir);
        }
    }

    // Pós-ordem
    public void posOrdem(Nodo raiz) {

        if (raiz != null) {

            posOrdem(raiz.filhoEsq);

            posOrdem(raiz.filhoDir);

            System.out.print(raiz.dado + " ");
        }
    }

    // In-ordem
    public void inOrdem(Nodo raiz) {

        if (raiz != null) {

            inOrdem(raiz.filhoEsq);

            System.out.print(raiz.dado + " ");

            inOrdem(raiz.filhoDir);
        }
    }
}