import java.util.Scanner;

public class ifelse {
    public static void main(String[] args) {
         var scanner = new Scanner(System.in);
        System.out.println("Olá, seja bem vindo ao programa de verificação de idade para CNH");
        System.out.println("-------------------------------------------------------------");
        System.out.println("Qual seu nome?");
        String nome = scanner.nextLine();
        System.out.println("Em que ano você nasceu?");
        int resposta = scanner.nextInt();
        System.out.println("Você é emancipado? (s/n)");
        String emancipado = scanner.next();
        int idade = 2026 - resposta;
        if (idade >= 18) {
            System.out.printf("%s tem %d anos, pode tirar a CNH", nome, idade);
        } else if (emancipado.equals("s") && idade >= 16) {
            System.out.printf("%s tem %d anos, pode tirar a CNH", nome, idade);
        } else if (emancipado.equals("n") && idade >= 16) {
            System.out.printf("%s tem %d anos, não pode tirar a CNH", nome, idade);
        } else if (idade < 16) {
            System.out.printf("%s tem %d anos, não pode tirar a CNH", nome, idade);
        } 
        scanner.close();
    }
    }