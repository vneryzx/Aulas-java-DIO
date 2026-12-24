import java.util.Scanner;

public class exercicio10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Carro carro = new Carro();
        int opcao;

        do {
            System.out.println("\n1 - Ligar\n2 - Desligar\n3 - Acelerar\n4 - Diminuir velocidade");
            System.out.println("5 - Virar à esquerda\n6 - Virar à direita\n7 - Ver velocidade");
            System.out.println("8 - Subir marcha\n9 - Reduzir marcha\n0 - Sair");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1: carro.ligar(); break;
                case 2: carro.desligar(); break;
                case 3: carro.acelerar(); break;
                case 4: carro.diminuirVelocidade(); break;
                case 5: carro.virar("esquerda"); break;
                case 6: carro.virar("direita"); break;
                case 7: carro.verificarVelocidade(); break;
                case 8: carro.trocarMarcha(1); break;
                case 9: carro.trocarMarcha(-1); break;
                case 0: System.out.println("Até logo!"); break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}

class Carro {
    private boolean ligado = false;
    private int marcha = 0;
    private int velocidade = 0;

    void ligar() {
        if (ligado) {
            System.out.println("O carro já está ligado.");
        } else {
            ligado = true;
            System.out.println("Carro ligado.");
        }
    }

    void desligar() {
        if (!estaLigado()) return;
        if (marcha != 0 || velocidade != 0) {
            System.out.println("Para desligar, pare o carro e coloque em ponto morto.");
        } else {
            ligado = false;
            System.out.println("Carro desligado.");
        }
    }

    void acelerar() {
        if (!estaLigado()) return;
        if (marcha == 0) {
            System.out.println("Não é possível acelerar em ponto morto.");
        } else if (velocidade == marcha * 20) {
            System.out.println(marcha == 6 ? "Velocidade máxima atingida." : "Suba a marcha.");
        } else {
            velocidade++;
            System.out.println("Velocidade: " + velocidade + " km/h");
        }
    }

    void diminuirVelocidade() {
        if (!estaLigado()) return;
        if (velocidade == 0) {
            System.out.println("O carro já está parado.");
        } else if (velocidade == (marcha - 1) * 20) {
            System.out.println("Reduza a marcha.");
        } else {
            velocidade--;
            System.out.println("Velocidade: " + velocidade + " km/h");
        }
    }

    // direcao: 1 sobe uma marcha, -1 reduz uma marcha (assim não dá para pular)
    void trocarMarcha(int direcao) {
        if (!estaLigado()) return;
        int nova = marcha + direcao;
        if (nova < 0 || nova > 6) {
            System.out.println("Essa marcha não existe.");
            return;
        }
        // velocidade necessária para passar de uma marcha para a outra
        int velocidadeDeTroca = Math.min(marcha, nova) * 20;
        if (velocidade != velocidadeDeTroca) {
            System.out.println("Para trocar, a velocidade deve ser " + velocidadeDeTroca + " km/h.");
        } else {
            marcha = nova;
            System.out.println("Marcha atual: " + marcha);
        }
    }

    void virar(String lado) {
        if (!estaLigado()) return;
        if (velocidade >= 1 && velocidade <= 40) {
            System.out.println("Virando à " + lado + ".");
        } else {
            System.out.println("Só é possível virar entre 1 e 40 km/h.");
        }
    }

    void verificarVelocidade() {
        if (!estaLigado()) return;
        System.out.println("Velocidade: " + velocidade + " km/h | Marcha: " + marcha);
    }

    private boolean estaLigado() {
        if (!ligado) {
            System.out.println("O carro está desligado.");
        }
        return ligado;
    }
}