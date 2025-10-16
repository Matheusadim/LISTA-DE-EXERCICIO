import java.util.Scanner;
import java.util.Stack;

public class Exercicio1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma sequência de caracteres:");
        String texto = scanner.nextLine();

        // a) Imprimir o texto na ordem inversa
        imprimirInverso(texto);

        // b) Verificar se é um palíndromo
        if (verificarPalindromo(texto)) {
            System.out.println("\nO texto é um palíndromo.");
        } else {
            System.out.println("\nO texto não é um palíndromo.");
        }
        scanner.close();
    }

    public static void imprimirInverso(String texto) {
        Stack<Character> pilha = new Stack<>();
        // Empilha cada caractere do texto
        for (char c : texto.toCharArray()) {
            pilha.push(c);
        }

        System.out.print("Texto na ordem inversa: ");
        // Desempilha e imprime para obter a ordem inversa
        while (!pilha.isEmpty()) {
            System.out.print(pilha.pop());
        }
    }

    public static boolean verificarPalindromo(String texto) {
        // Prepara o texto: remove espaços e pontos e converte para minúsculas
        String textoTratado = texto.replaceAll("[\\s.]", "").toLowerCase();
        Stack<Character> pilha = new Stack<>();
        
        // Empilha todos os caracteres do texto tratado
        for (char c : textoTratado.toCharArray()) {
            pilha.push(c);
        }

        // Constrói a string invertida desempilhando os caracteres
        StringBuilder textoInvertido = new StringBuilder();
        while (!pilha.isEmpty()) {
            textoInvertido.append(pilha.pop());
        }

        // Compara o texto original tratado com sua versão invertida
        return textoTratado.equals(textoInvertido.toString());
    }
}