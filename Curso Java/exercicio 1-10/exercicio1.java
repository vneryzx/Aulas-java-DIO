import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Qual o seu nome?");
        String nome = scanner.nextLine();
        System.out.println("Em que ano vc nasceu?");
        int ano = scanner.nextInt();
        int idade = 2026 - ano;
        System.out.printf("Olá, %s! Você tem %d anos%n", nome, idade);
        scanner.close();
    }
    
}
