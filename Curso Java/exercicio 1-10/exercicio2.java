import java.util.Scanner;

public class exercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o lado do quadrado:");
        var lado = scanner.nextFloat();
        var area = lado * lado;
        System.out.printf("A área do quadrado é: %.2f%n", area);
        scanner.close();
    }
    
}
