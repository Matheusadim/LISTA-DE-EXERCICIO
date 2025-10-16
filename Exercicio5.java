import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.Stack;

public class Exercicio5 {
    public static void main(String[] args) {
        Queue<Integer> F = new LinkedList<>();
        Stack<Integer> P = new Stack<>();
        Random random = new Random();

        for (int i = 0; i < 1000; i++) {
            int numeroSorteado = random.nextInt(500); // Sorteia números de 0 a 499 para forçar repetições

            if (F.contains(numeroSorteado)) {
                P.push(numeroSorteado); // Insere na pilha se já existir na fila
            } else {
                F.add(numeroSorteado); // Insere na fila se for inédito
            }
        }

        System.out.println("Fila F (números distintos):");
        System.out.println(F);
        System.out.println("\nPilha P (números repetidos):");
        System.out.println(P);
    }
}