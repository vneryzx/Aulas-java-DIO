import java.util.Scanner;

public class ifelse {
    public static void main(String[] args) {
         var scanner = new Scanner(System.in);
        System.out.println("Em que ano você nasceu?");
        int resposta = scanner.nextInt();
        int idade = 2026 - resposta;
        var maior = idade >= 18;
        if(maior == true){
            System.out.printf("Você tem %d anos, ja pode dirigir!", idade);
        } else {
            System.out.printf("Você tem %d anos, é criança.", idade);
        }
        }
    }