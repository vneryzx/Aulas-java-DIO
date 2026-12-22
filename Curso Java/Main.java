import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ola, qual seu nome?: ");
        String nome = scanner.next();
        System.out.println(nome + ", qual a versão do seu JDK?: ");
        int jdk = scanner.nextInt();
        System.out.println("Quantos anos você tem?: ");
        int idade = scanner.nextInt();
        System.out.printf("Olá, %s! Configurando a JDK na versão: %d%n", nome, jdk);
        System.out.printf("%d anos! Ta aprendendo Java pq maluco?%n", idade);
    }
}
 