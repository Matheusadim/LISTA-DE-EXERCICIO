import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Queue<Aviao> filaDecolagem = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- Controle de Pista de Decolagem ---");
            System.out.println("1: Listar número de aviões aguardando");
            System.out.println("2: Autorizar a decolagem do primeiro avião");
            System.out.println("3: Adicionar um avião à fila");
            System.out.println("4: Listar todos os aviões na fila");
            System.out.println("5: Listar características do primeiro avião");
            System.out.println("0: Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer

            switch (opcao) {
                case 1:
                    System.out.println("Número de aviões aguardando: " + filaDecolagem.size());
                    break;
                case 2:
                    if (filaDecolagem.isEmpty()) {
                        System.out.println("Não há aviões na fila para decolar.");
                    } else {
                        Aviao aviaoDecolando = filaDecolagem.poll();
                        System.out.println("O avião " + aviaoDecolando + " decolou.");
                    }
                    break;
                case 3:
                    System.out.print("Digite o nome do avião: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite o identificador do avião: ");
                    int id = scanner.nextInt();
                    filaDecolagem.add(new Aviao(nome, id));
                    System.out.println("Avião adicionado à fila.");
                    break;
                case 4:
                    if (filaDecolagem.isEmpty()) {
                        System.out.println("A fila de espera está vazia.");
                    } else {
                        System.out.println("Aviões na fila de espera: " + filaDecolagem);
                    }
                    break;
                case 5:
                     if (filaDecolagem.isEmpty()) {
                        System.out.println("Não há aviões na fila.");
                    } else {
                        System.out.println("Características do primeiro avião da fila: " + filaDecolagem.peek());
                    }
                    break;
                case 0:
                    System.out.println("Encerrando o sistema.");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}