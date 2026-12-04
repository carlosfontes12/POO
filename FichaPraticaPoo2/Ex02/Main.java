package FichaPraticaPoo2.Ex02;

import java.sql.SQLOutput;

public class Main {

    public static void main(String[] args) {


        ContaBancaria conta1 = new ContaBancaria("PT 50 2222 4444 1111 2222", "Carlos Fontes", 125.00, 2020, 0.5, 0.00);
        ContaBancaria conta2 = new ContaBancaria("PT 50 1111 3333 7777 4444", "André Fontes", 200.00, 2010, 0.5, 1500.00);
        ContaBancaria conta3 = new ContaBancaria("PT 50 3333 9999 7777 1111", "Helena Fontes", 250.00, 2000, 0.5, 125.00);


        System.out.println("========== DEPOSITO ==========");
        conta1.depositar(5000);
        conta2.depositar(2000);
        conta3.depositar(1000);
        System.out.println("============================");
        conta1.exibirDetalhes();
        conta2.exibirDetalhes();
        conta3.exibirDetalhes();
        System.out.println("====== TRANSFERENCIA RECUSADA ============");
        conta3.pedirEmprestimo(6000);
        System.out.println("====== TRANSFERENCIA VALIDAS ============");
        conta1.pedirEmprestimo(1000);
        System.out.println("====== SALDO FINAL ============");
        conta1.exibirDetalhes();
        conta2.exibirDetalhes();
        conta3.exibirDetalhes();
        System.out.println("====== VALOR DIVIDA  ============");
        System.out.println(conta1.getTitular() + " valor em divida: " + conta1.getValorDivida());
        System.out.println(conta2.getTitular() + " valor em divida: " + conta2.getValorDivida());
        System.out.println(conta3.getTitular() + " valor em divida: " + conta3.getValorDivida());


    }
}
