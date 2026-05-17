package estrutura_dados.fila;

/*
 * Exercício:
 * Implementar uma estrutura de dados do tipo Fila Circular
 * utilizando vetor estático em Java.
 *
 * Funcionalidades:
 * - Inserir elementos na fila
 * - Remover elementos da fila
 * - Mostrar todos os elementos
 * - Mostrar o primeiro elemento
 * - Verificar espaço disponível
 * - Limpar a fila
 */

import javax.swing.JOptionPane;

public class UsaFila {

    public static void main(String[] args) {

        Fifo minhaFila = new Fifo();

        int opcao = 0;

        do {

            try {

                String entrada = JOptionPane.showInputDialog(
                        "=== SISTEMA DE FILA ===\n\n" +
                                "1 - Inserir\n" +
                                "2 - Remover\n" +
                                "3 - Mostrar tudo\n" +
                                "4 - Mostrar primeiro\n" +
                                "5 - Verificar espaço\n" +
                                "6 - Limpar fila\n" +
                                "9 - Sair\n\n" +
                                "Escolha uma opção:"
                );

                opcao = Integer.parseInt(entrada);

                switch (opcao) {

                    case 1:

                        entrada = JOptionPane.showInputDialog("Informe um valor:");

                        int valorInserir = Integer.parseInt(entrada);

                        if (minhaFila.enqueue(valorInserir)) {
                            System.out.println("Valor inserido com sucesso.");
                        } else {
                            System.out.println("A fila está cheia.");
                        }

                        break;

                    case 2:

                        if (minhaFila.estaVazia()) {
                            System.out.println("A fila está vazia.");
                        } else {
                            System.out.println("Valor removido: " + minhaFila.dequeue());
                        }

                        break;

                    case 3:

                        minhaFila.mostrarTudo();

                        break;

                    case 4:

                        if (minhaFila.estaVazia()) {
                            System.out.println("A fila está vazia.");
                        } else {
                            System.out.println("Primeiro valor: " + minhaFila.buscarCabeca());
                        }

                        break;

                    case 5:

                        System.out.println("Espaço disponível: " + minhaFila.medirEspaco());

                        break;

                    case 6:

                        minhaFila.limpar();

                        System.out.println("Fila limpa.");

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