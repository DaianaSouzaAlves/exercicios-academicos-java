package estrutura_dados.fila_dinamica;

/*
 * Exercício:
 * Desenvolver uma fila FIFO utilizando
 * lista duplamente encadeada com alocação dinâmica em Java.
 *
 * Funcionalidades:
 * - Inserir elementos na fila
 * - Retirar elementos da fila
 * - Mostrar elementos
 * - Mostrar fila invertida
 * - Mostrar cabeça da fila
 * - Calcular média das idades
 * - Procurar matrícula
 * - Limpar fila
 */

import java.util.Scanner;

public class UsaFila {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Fila fila = new Fila();

        int opcao;

        do {

            System.out.println("\n=== SISTEMA DE FILA ===");
            System.out.println("1 - Inserir");
            System.out.println("2 - Retirar");
            System.out.println("3 - Mostrar");
            System.out.println("4 - Mostrar invertido");
            System.out.println("5 - Mostrar cabeça");
            System.out.println("6 - Média das idades");
            System.out.println("7 - Procurar matrícula");
            System.out.println("8 - Limpar fila");
            System.out.println("9 - Sair");

            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:

                    System.out.print("Matricula: ");
                    int matricula = sc.nextInt();

                    System.out.print("Idade: ");
                    int idade = sc.nextInt();

                    fila.inserir(matricula, idade);

                    System.out.println("Elemento inserido.");

                    break;

                case 2:

                    int removido = fila.retirar();

                    if (removido == -1) {
                        System.out.println("Fila vazia.");
                    } else {
                        System.out.println("Matricula removida: " + removido);
                    }

                    break;

                case 3:

                    fila.mostrar();

                    break;

                case 4:

                    fila.mostrarInvertido();

                    break;

                case 5:

                    int cabeca = fila.buscarCabeca();

                    if (cabeca == -1) {
                        System.out.println("Fila vazia.");
                    } else {
                        System.out.println("Cabeça da fila: " + cabeca);
                    }

                    break;

                case 6:

                    System.out.println("Média das idades: " + fila.mediaIdade());

                    break;

                case 7:

                    System.out.print("Informe a matrícula: ");

                    int busca = sc.nextInt();

                    int idadeEncontrada = fila.procurar(busca);

                    if (idadeEncontrada == -1) {
                        System.out.println("Matrícula não encontrada.");
                    } else {
                        System.out.println("Idade encontrada: " + idadeEncontrada);
                    }

                    break;

                case 8:

                    fila.limpar();

                    System.out.println("Fila limpa.");

                    break;

                case 9:

                    System.out.println("Programa encerrado.");

                    break;

                default:

                    System.out.println("Opção inválida.");
            }

        } while (opcao != 9);

        sc.close();
    }
}
