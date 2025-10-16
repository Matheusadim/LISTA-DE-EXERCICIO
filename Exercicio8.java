import java.util.Random;
import java.util.Stack;

public class Exercicio8 {
    private Stack<Integer> P = new Stack<>(); // Pilha para positivos
    private Stack<Integer> N = new Stack<>(); // Pilha para negativos

    public void processarNumeros() {
        Random random = new Random();
        for (int i = 0; i < 1000; i++) {
            int numero = random.nextInt(201) - 100; // Números entre -100 e 100

            if (numero > 0) {
                P.push(numero); // Se positivo, inserir na pilha P
            } else if (numero < 0) {
                N.push(numero); // Se negativo, inserir na pilha N
            } else { // Se zero
                if (!P.isEmpty() && !N.isEmpty()) {
                    // Retirar um elemento de cada pilha e imprimir
                    System.out.println("Sorteado 0. Removendo de P: " + P.pop() + " e de N: " + N.pop());
                } else {
                     System.out.println("Sorteado 0, mas uma ou ambas as pilhas estão vazias.");
                }
            }
        }
    }

    public void imprimirPilhas() {
        System.out.println("\nPilha P (Positivos): " + P);
        System.out.println("Pilha N (Negativos): " + N);
    }
    
    public static void main(String[] args) {
        Exercicio8 teste = new Exercicio8();
        teste.processarNumeros();
        teste.imprimirPilhas();
    }
}