import java.util.Scanner;

public class math {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        var a = scanner.nextFloat();
        System.out.println("Digite o segundo número: ");
        var b = scanner.nextFloat();

        // Adição
        var soma = a + b;
        System.out.println(a + " + " + b + " = " + soma);

        // Subtração
        var subtracao = a - b;
        System.out.println(a + " - " + b + " = " + subtracao);

        // Multiplicação
        var multiplicacao = a * b;
        System.out.println(a + " * " + b + " = " + multiplicacao);

        // Divisão
        var divisao = a / b;
        System.out.println(a + " / " + b + " = " + divisao);

        // Módulo
        var modulo = a % b;
        System.out.println(a + " % " + b + " = " + modulo);

        scanner.close();
    }
}
