import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a altura do retângulo:");
        var altura = scanner.nextFloat();
        System.out.println("Digite a largura:");
        var largura = scanner.nextFloat();
        var area = altura * largura;
        System.out.printf("A área do retângulo é: %.2f%n", area);
        scanner.close();
    }
    
}
