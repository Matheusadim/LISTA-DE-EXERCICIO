public class Exercicio10 {

    public static long potenciaRecursiva(int a, int b) {
        // Caso base: qualquer número elevado a 0 é 1.
        if (b == 0) {
            return 1;
        }
        // Caso base: qualquer número elevado a 1 é ele mesmo.
        if (b == 1) {
            return a;
        }
        // Passo recursivo: a^b = a * a^(b-1)
        return a * potenciaRecursiva(a, b - 1);
    }

    public static void main(String[] args) {
        int a = 3;
        int b = 4;
        long resultado = potenciaRecursiva(a, b);
        System.out.println(a + " elevado a " + b + " é: " + resultado); // Deve ser 81

        a = 5;
        b = 3;
        resultado = potenciaRecursiva(a, b);
        System.out.println(a + " elevado a " + b + " é: " + resultado); // Deve ser 125
    }
}