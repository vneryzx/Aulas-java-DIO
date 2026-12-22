import java.util.Scanner;

public class math {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        int a = scanner.nextInt();
        System.out.println("Digite o segundo número: ");
        int b = scanner.nextInt();

        // Adição
        int soma = a + b;
        System.out.println(a + " + " + b + " = " + soma);

        // Subtração
        int subtracao = a - b;
        System.out.println(a + " - " + b + " = " + subtracao);

        // Multiplicação
        int multiplicacao = a * b;
        System.out.println(a + " * " + b + " = " + multiplicacao);

        // Divisão
        int divisao = a / b;
        System.out.println(a + " / " + b + " = " + divisao);

        // Módulo
        int modulo = a % b;
        System.out.println(a + " % " + b + " = " + modulo);
    }
}
