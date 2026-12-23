import java.util.Scanner;

public class exercicio7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int numero = scanner.nextInt();
        System.out.println("Digite um numero maior que o primeiro: ");
        int numero2 = scanner.nextInt();
        if (numero2 <= numero) {
            System.out.println("O segundo numero deve ser maior que o primeiro.");
        } else {
            System.out.println("Digite 1 para ver os numeros impares e 2 para ver os numeros pares: ");
            String opcao = scanner.next();
            if (opcao.equalsIgnoreCase("1")) {
                System.out.println("Numeros impares entre " + numero + " e " + numero2 + ":");
                for (int i = numero + 1; i < numero2; i++) {
                    if (i % 2 != 0) {
                        System.out.println(i);
                    }
                }
            } else if (opcao.equalsIgnoreCase("2")) {
                System.out.println("Numeros pares entre " + numero + " e " + numero2 + ":");
                for (int i = numero + 1; i < numero2; i++) {
                    if (i % 2 == 0) {
                        System.out.println(i);
                    }
                }
            } else {
                System.out.println("Opcao invalida.");
            }
        }
        scanner.close();
    }
}