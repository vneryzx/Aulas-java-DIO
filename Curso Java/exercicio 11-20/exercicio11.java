import java.util.Scanner;

public class exercicio11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MaquinaDeBanho maquina = new MaquinaDeBanho();
        int opcao;

        do {
            System.out.println("\n1 - Dar banho\n2 - Abastecer água\n3 - Abastecer shampoo");
            System.out.println("4 - Ver nível de água\n5 - Ver nível de shampoo\n6 - Tem pet na máquina?");
            System.out.println("7 - Colocar pet\n8 - Retirar pet\n9 - Limpar máquina\n0 - Sair");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1: maquina.darBanho(); break;
                case 2: maquina.abastecerAgua(); break;
                case 3: maquina.abastecerShampoo(); break;
                case 4: maquina.verificarAgua(); break;
                case 5: maquina.verificarShampoo(); break;
                case 6: maquina.verificarPet(); break;
                case 7: maquina.colocarPet(); break;
                case 8: maquina.retirarPet(); break;
                case 9: maquina.limpar(); break;
                case 0: System.out.println("Até logo!"); break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}

class MaquinaDeBanho {
    private int agua = 0;
    private int shampoo = 0;
    private boolean temPet = false;
    private boolean petLimpo = false;
    private boolean maquinaSuja = false;

    void colocarPet() {
        if (temPet) {
            System.out.println("Já há um pet na máquina.");
        } else if (maquinaSuja) {
            System.out.println("Limpe a máquina antes de colocar outro pet.");
        } else {
            temPet = true;
            petLimpo = false;
            System.out.println("Pet colocado na máquina.");
        }
    }

    void darBanho() {
        if (!temPet) {
            System.out.println("Não há pet na máquina.");
        } else if (consumir(10, 2)) {
            petLimpo = true;
            System.out.println("Banho concluído!");
        }
    }

    void retirarPet() {
        if (!temPet) {
            System.out.println("Não há pet na máquina.");
            return;
        }
        temPet = false;
        if (petLimpo) {
            System.out.println("Pet limpo retirado.");
        } else {
            maquinaSuja = true;
            System.out.println("Pet retirado sem banho. É necessário limpar a máquina.");
        }
    }

    void limpar() {
        if (temPet) {
            System.out.println("Retire o pet antes de limpar.");
        } else if (consumir(3, 1)) {
            maquinaSuja = false;
            System.out.println("Máquina limpa.");
        }
    }

    void abastecerAgua() {
        agua = Math.min(agua + 2, 30);
        verificarAgua();
    }

    void abastecerShampoo() {
        shampoo = Math.min(shampoo + 2, 10);
        verificarShampoo();
    }

    void verificarAgua() {
        System.out.println("Água: " + agua + "/30 litros");
    }

    void verificarShampoo() {
        System.out.println("Shampoo: " + shampoo + "/10 litros");
    }

    void verificarPet() {
        System.out.println(temPet ? "Há um pet na máquina." : "A máquina está sem pet.");
    }

    private boolean consumir(int litrosAgua, int litrosShampoo) {
        if (agua < litrosAgua || shampoo < litrosShampoo) {
            System.out.println("Abasteça: são necessários " + litrosAgua + " L de água e "
                    + litrosShampoo + " L de shampoo.");
            return false;
        }
        agua -= litrosAgua;
        shampoo -= litrosShampoo;
        return true;
    }
}