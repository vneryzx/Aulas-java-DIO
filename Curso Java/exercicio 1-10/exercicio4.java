import java.util.Scanner;

public class exercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o nome da primeira pessoa:");
        String nome1 = scanner.nextLine();
        System.out.println("Digite o nome da segunda pessoa:");
        String nome2 = scanner.nextLine();
        System.out.println("Digite a idade da primeira pessoa:");
        int idade1 = scanner.nextInt();
        System.out.println("Digite a idade da segunda pessoa:");
        int idade2 = scanner.nextInt();
        System.out.printf("%s tem %d anos e %s tem %d anos.%n", nome1, idade1, nome2, idade2);
        int diferenca = Math.abs(idade1 - idade2);
        System.out.printf("A diferença de idade entre %s e %s é de %d anos.%n", nome1, nome2, diferenca);
        scanner.close();

    }
    
}
