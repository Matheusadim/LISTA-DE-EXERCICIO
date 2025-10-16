import java.util.Stack;
import java.util.Scanner;

public class Exercicio2 {

    public static void removerItem(Stack<Integer> pilha, int chave) {
        Stack<Integer> pilhaAuxiliar = new Stack<>();

        // Move os elementos para a pilha auxiliar, exceto o item a ser removido
        while (!pilha.isEmpty()) {
            int item = pilha.pop();
            if (item != chave) {
                pilhaAuxiliar.push(item);
            }
        }

        // Retorna os elementos para a pilha original, restaurando a ordem
        while (!pilhaAuxiliar.isEmpty()) {
            pilha.push(pilhaAuxiliar.pop());
        }
    }

    public static void main(String[] args) {
        Stack<Integer> minhaPilha = new Stack<>();
        minhaPilha.push(10);
        minhaPilha.push(20);
        minhaPilha.push(30);
        minhaPilha.push(40);
        minhaPilha.push(50);

        System.out.println("Pilha original: " + minhaPilha);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o item (chave c) a ser removido: ");
        int chaveParaRemover = scanner.nextInt();

        removerItem(minhaPilha, chaveParaRemover);

        System.out.println("Pilha após a remoção: " + minhaPilha);
        scanner.close();
    }
}