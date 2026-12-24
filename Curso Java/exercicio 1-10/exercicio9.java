import java.math.BigDecimal;
import java.util.Scanner;

public class exercicio9 {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ContaBancaria conta = criarConta();
        String opcao;

        do {
            System.out.println("\n1-Saldo  2-Cheque especial  3-Depositar  4-Sacar");
            System.out.println("5-Pagar boleto  6-Está usando cheque especial?  0-Sair");
            opcao = scanner.nextLine().trim();

            try {
                switch (opcao) {
                    case "1" -> System.out.println("Saldo: R$ " + conta.getSaldo());
                    case "2" -> System.out.println("Limite: R$ " + conta.getLimiteChequeEspecial()
                            + " | Usado: R$ " + conta.getChequeEspecialUsado()
                            + " | Taxa pendente: R$ " + conta.getTaxaPendente());
                    case "3" -> {
                        conta.depositar(lerValor("Valor do depósito: "));
                        System.out.println("Depósito realizado.");
                    }
                    case "4" -> informar(conta.sacar(lerValor("Valor do saque: ")));
                    case "5" -> informar(conta.pagarBoleto(lerValor("Valor do boleto: ")));
                    case "6" -> System.out.println(conta.estaUsandoChequeEspecial() ? "Sim" : "Não");
                    case "0" -> System.out.println("Até logo!");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Valor inválido.");
            }
        } while (!opcao.equals("0"));
    }

    private static ContaBancaria criarConta() {
        while (true) {
            try {
                return new ContaBancaria(lerValor("Depósito inicial: "));
            } catch (IllegalArgumentException e) {
                System.out.println("Valor inválido.");
            }
        }
    }

    // Aceita 10.50 ou 10,50 (sem separador de milhar)
    private static BigDecimal lerValor(String mensagem) {
        System.out.print(mensagem);
        return new BigDecimal(scanner.nextLine().trim().replace(",", "."));
    }

    private static void informar(boolean sucesso) {
        System.out.println(sucesso ? "Operação realizada." : "Saldo e limite insuficientes.");
    }
}