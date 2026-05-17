package estrutura_dados.pilha;

/*
 * Exercício:
 * Implementar uma estrutura de dados do tipo Pilha
 * utilizando vetor estático em Java.
 *
 * Funcionalidades:
 * - Inserir elementos
 * - Retirar elementos
 * - Mostrar topo
 * - Verificar espaço
 * - Limpar pilha
 */

import javax.swing.JOptionPane;

public class UsaPilha {

    public static void main(String[] args) {

        Pilha minhaPilha = new Pilha();
        int opcao = 0;

        do {

            try {

                String entrada = JOptionPane.showInputDialog(
                        "=== SISTEMA DE PILHA ===\n\n" +
                                "1 - Inserir\n" +
                                "2 - Retirar\n" +
                                "3 - Mostrar tudo\n" +
                                "4 - Mostrar topo\n" +
                                "5 - Verificar espaço\n" +
                                "6 - Limpar pilha\n" +
                                "9 - Sair\n\n" +
                                "Escolha uma opção:"
                );

                opcao = Integer.parseInt(entrada);

                switch (opcao) {

                    case 1:

                        entrada = JOptionPane.showInputDialog("Informe um valor:");

                        int valorInserir = Integer.parseInt(entrada);

                        if (minhaPilha.inserir(valorInserir)) {
                            System.out.println("Valor inserido com sucesso.");
                        } else {
                            System.out.println("A pilha está cheia.");
                        }

                        break;

                    case 2:

                        if (minhaPilha.estaVazia()) {
                            System.out.println("A pilha está vazia.");
                        } else {
                            System.out.println("Valor removido: " + minhaPilha.retirar());
                        }

                        break;

                    case 3:

                        minhaPilha.mostrarTudo();

                        break;

                    case 4:

                        if (minhaPilha.estaVazia()) {
                            System.out.println("A pilha está vazia.");
                        } else {
                            System.out.println("Topo da pilha: " + minhaPilha.mostrarTopo());
                        }

                        break;

                    case 5:

                        System.out.println("Espaço disponível: " + minhaPilha.medirEspaco());

                        break;

                    case 6:

                        minhaPilha.limpar();
                        System.out.println("Pilha limpa.");

                        break;

                    case 9:

                        System.out.println("Programa encerrado.");

                        break;

                    default:

                        System.out.println("Opção inválida.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Digite apenas números.");
            }

        } while (opcao != 9);
    }
}