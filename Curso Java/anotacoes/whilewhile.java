import java.util.Scanner;

public class whilewhile {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        var name = "";
        while (!name.equals("exit")) {
            System.out.println("Digite seu nome (ou 'exit' para sair): ");
            name = scanner.nextLine();
            if (!name.equals("exit")) {
                System.out.println("Olá, " + name);
            }
        }
        scanner.close();
    }
    
}
