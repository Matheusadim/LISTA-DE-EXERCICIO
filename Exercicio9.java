import java.util.Arrays;
import java.util.List;

public class Exercicio9 {

    public static int somaRecursiva(List<Integer> lista) {
        // Caso base: se a lista estiver vazia, a soma é 0.
        if (lista.isEmpty()) {
            return 0;
        } else {
            // Passo recursivo: soma o primeiro elemento com a soma do restante da lista.
            int primeiroElemento = lista.get(0);
            List<Integer> restoDaLista = lista.subList(1, lista.size());
            return primeiroElemento + somaRecursiva(restoDaLista);
        }
    }

    public static void main(String[] args) {
        List<Integer> minhaLista = Arrays.asList(1, 2, 3, 4);
        int resultado = somaRecursiva(minhaLista);
        System.out.println("A lista é: " + minhaLista);
        System.out.println("A soma dos elementos é: " + resultado); // Deve retornar 10

        List<Integer> outraLista = Arrays.asList(10, 20, 30);
        resultado = somaRecursiva(outraLista);
        System.out.println("A lista é: " + outraLista);
        System.out.println("A soma dos elementos é: " + resultado); // Deve retornar 60
    }
}