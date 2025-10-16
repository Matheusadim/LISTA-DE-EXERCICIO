import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.Stack;
import java.util.ArrayList;

public class Exercicio6 {
    public static void main(String[] args) {
        Queue<Integer> fila = new LinkedList<>();
        Stack<Integer> pilha = new Stack<>();
        Random random = new Random();
        ArrayList<Integer> numeros = new ArrayList<>();

        // Gera 1000 números positivos e 1000 negativos
        for (int i = 0; i < 1000; i++) {
            numeros.add(random.nextInt(1000) + 1);      // Positivos
            numeros.add((random.nextInt(1000) + 1) * -1); // Negativos
        }

        // Embaralha e insere na fila
        Collections.shuffle(numeros);
        fila.addAll(numeros);

        System.out.println("Iniciando processamento da fila...");

        while(!fila.isEmpty()){
            int primeiroDaFila = fila.peek();

            if (primeiroDaFila > 0) {
                // Se positivo, retira da fila e empilha
                pilha.push(fila.poll());
                System.out.println("Empilhou: " + primeiroDaFila);
            } else {
                // Se negativo, retira da fila
                fila.poll(); 
                if (!pilha.isEmpty()) {
                    // E se a pilha não estiver vazia, desempilha e imprime
                    int topoPilha = pilha.pop();
                    System.out.println("Número negativo encontrado. Desempilhou: " + topoPilha);
                } else {
                    System.out.println("Número negativo encontrado, mas a pilha está vazia.");
                }
            }
        }
        System.out.println("\nProcessamento finalizado.");
    }
}