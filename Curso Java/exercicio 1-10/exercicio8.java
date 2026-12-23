import java.util.Scanner;

public class exercicio8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int numero = scanner.nextInt();
        System.out.println("Digite um numero maior que o primeiro: ");
        int numero2 = scanner.nextInt();
        while (numero2 <= numero) {
            System.out.println("O segundo numero deve ser maior que o primeiro. Digite novamente: ");
            numero2 = scanner.nextInt();
        }
        while (numero2 % numero != 0) {
            System.out.println("O segundo numero deve ser múltiplo do primeiro. Digite novamente: ");
            numero2 = scanner.nextInt();
        }
        System.out.println("O resto da divisão de " + numero2 + " por " + numero + " é: " + (numero2 % numero));
    scanner.close();
    }
}
