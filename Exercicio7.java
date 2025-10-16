import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.Stack;

public class Exercicio7 {

    public static void inverterFila(Queue<Integer> fila) {
        if (fila == null || fila.isEmpty()) {
            return;
        }
        
        Stack<Integer> pilhaAuxiliar = new Stack<>();

        // Esvazia a fila e empilha seus elementos
        while (!fila.isEmpty()) {
            pilhaAuxiliar.push(fila.poll());
        }

        // Esvazia a pilha e preenche a fila novamente (agora invertida)
        while (!pilhaAuxiliar.isEmpty()) {
            fila.add(pilhaAuxiliar.pop());
        }
    }

    public static void main(String[] args) {
        Queue<Integer> minhaFila = new LinkedList<>();
        Random random = new Random();

        // Preenche a fila com 20 inteiros aleatórios
        for (int i = 0; i < 20; i++) {
            minhaFila.add(random.nextInt(200));
        }

        System.out.println("Fila original: \n" + minhaFila);

        inverterFila(minhaFila);

        System.out.println("\nFila após a inversão: \n" + minhaFila);
    }
}