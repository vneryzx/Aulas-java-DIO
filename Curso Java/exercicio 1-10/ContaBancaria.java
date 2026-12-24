import java.math.BigDecimal;
import java.math.RoundingMode;

public class ContaBancaria {
    private BigDecimal saldo;                 // negativo = usando cheque especial
    private final BigDecimal limiteChequeEspecial;
    private BigDecimal taxaPendente = BigDecimal.ZERO;

    public ContaBancaria(BigDecimal depositoInicial) {
        validar(depositoInicial);
        saldo = depositoInicial;
        limiteChequeEspecial = depositoInicial.compareTo(new BigDecimal("500")) <= 0
                ? new BigDecimal("50.00")
                : depositoInicial.multiply(new BigDecimal("0.50")).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getSaldo() { return saldo; }

    public BigDecimal getLimiteChequeEspecial() { return limiteChequeEspecial; }

    public BigDecimal getTaxaPendente() { return taxaPendente; }

    public BigDecimal getChequeEspecialUsado() {
        return saldo.negate().max(BigDecimal.ZERO);
    }

    public BigDecimal getDisponivel() {
        return saldo.add(limiteChequeEspecial).max(BigDecimal.ZERO);
    }

    public boolean estaUsandoChequeEspecial() {
        return saldo.signum() < 0;
    }

    public void depositar(BigDecimal valor) {
        validar(valor);
        saldo = saldo.add(valor);   // primeiro cobre o cheque especial
        cobrarTaxa();               // depois paga a taxa com o que sobrar
    }

    public boolean sacar(BigDecimal valor) {
        return debitar(valor);
    }

    public boolean pagarBoleto(BigDecimal valor) {
        return debitar(valor);
    }

    private boolean debitar(BigDecimal valor) {
        validar(valor);
        if (valor.compareTo(getDisponivel()) > 0) {
            return false;
        }
        BigDecimal usadoAntes = getChequeEspecialUsado();
        saldo = saldo.subtract(valor);
        BigDecimal usadoAgora = getChequeEspecialUsado().subtract(usadoAntes);
        BigDecimal taxa = usadoAgora.multiply(new BigDecimal("0.20"))
                .setScale(2, RoundingMode.HALF_UP);
        taxaPendente = taxaPendente.add(taxa);
        return true;
    }

    private void cobrarTaxa() {
        BigDecimal pagamento = taxaPendente.min(saldo.max(BigDecimal.ZERO));
        saldo = saldo.subtract(pagamento);
        taxaPendente = taxaPendente.subtract(pagamento);
    }

    private void validar(BigDecimal valor) {
        if (valor.signum() <= 0 || valor.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Valor inválido.");
        }
    }
}