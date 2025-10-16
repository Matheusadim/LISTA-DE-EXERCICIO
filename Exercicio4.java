import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.Stack;

public class Exercicio4 {

    public static Queue<Integer> inverterFila(Queue<Integer> filaOriginal) {
        Stack<Integer> pilhaAuxiliar = new Stack<>();
        // Passa todos os elementos da fila para a pilha
        while (!filaOriginal.isEmpty()) {
            pilhaAuxiliar.push(filaOriginal.poll());
        }

        Queue<Integer> filaInvertida = new LinkedList<>();
        // Passa os elementos da pilha para a nova fila, invertendo a ordem
        while (!pilhaAuxiliar.isEmpty()) {
            filaInvertida.add(pilhaAuxiliar.pop());
        }
        return filaInvertida;
    }

    public static void main(String[] args) {
        Queue<Integer> F1 = new LinkedList<>();
        Random random = new Random();

        // Preenche F1 com 100 números aleatórios
        for (int i = 0; i < 100; i++) {
            F1.add(random.nextInt(1000)); // Números aleatórios de 0 a 999
        }

        System.out.println("Fila F1 (Original): " + F1);

        Queue<Integer> F2 = inverterFila(F1);

        System.out.println("Fila F2 (Invertida): " + F2);
    }
}