package Desafio5;

public class Main {
    static void main() {

        ContaCorrente contaCorrente = new ContaCorrente(0);
        contaCorrente.depositar(17.89);
        contaCorrente.consultaSaldo();

        ContaPoupanca contaPoupanca = new ContaPoupanca(0);
        contaPoupanca.depositar(100);
        contaPoupanca.consultaSaldo();

    }
}
