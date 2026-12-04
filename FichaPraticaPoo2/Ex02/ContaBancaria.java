package FichaPraticaPoo2.Ex02;

public class ContaBancaria {

    private String iban;
    private String titular;
    private double saldo = 0;
    private int anoAbertura = 2025;
    private double margemEmprestimo = 0.5;
    private double valorDivida = 0;

    public ContaBancaria(String iban, String titular, double saldo, int anoAbertura, double margemEmprestimo, double valorDivida) {
        this.iban = iban;
        this.titular = titular;
        this.saldo = saldo;
        this.anoAbertura = anoAbertura;
        this.margemEmprestimo = margemEmprestimo;
        this.valorDivida = valorDivida;
    }

    public double getValorDivida() {
        return valorDivida;
    }

    public ContaBancaria(String iban, String titular) {
        this.iban = iban;
        this.titular = titular;
    }

    public String getIban() {
        return iban;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valorDepositado) {
        this.saldo = saldo + valorDepositado;
        System.out.println(valorDepositado + "€ depositados na conta " + titular);

    }

    public void levantar(double valorLevantado) {
        if (saldo < valorLevantado) {
            System.out.println("Saldo insuficiente na conta");
            System.out.println("Levantamento de " + valorLevantado + " recusado");
        } else {
            this.saldo = saldo - valorLevantado;
            System.out.println(valorLevantado + "€ levantados da conta");
        }
    }

    public void transferencia(ContaBancaria contaDestino, double valorTransferir) {
        if (this.saldo >= valorTransferir) {
            this.saldo -= valorTransferir;
            System.out.println(valorTransferir + "€ transferidos da conta " + iban + " para a conta " + contaDestino.getIban());

        } else {

            System.out.println("Saldo insuficiente para transferir" + valorTransferir + "na conta" + this.titular + "para a conta do" + contaDestino.titular);
        }

    }

    public void exibirDetalhes() {
        System.out.println(this.titular + " | " + this.iban + " | " + this.saldo);
    }

    public void pedirEmprestimo(double valorPedir) {

        if (valorPedir > this.saldo * this.margemEmprestimo) {
            System.out.println("Não é possivel fazer o emprestimo");
        } else if (this.valorDivida != 0) {
            System.out.println("Erro! Tem valor em divida");
        } else {
            this.saldo += valorPedir;
            this.valorDivida = valorPedir;
            System.out.println("Transferencia efetua com sucesso!!!");
        }

    }

    public void amortizarEmprestimo(ContaBancaria conta, double valorAmortizar) {

        if (this.valorDivida > valorAmortizar && this.saldo > valorAmortizar) {
            this.valorDivida -= valorAmortizar;
            this.saldo -= valorAmortizar;
        } else {
            System.out.println("Erro...");
        }

    }
}
