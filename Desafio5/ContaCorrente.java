package Desafio5;

public class ContaCorrente extends ContaBancaria{


    @Override
    public void depositar(double valor){
        System.out.println("\nValor de R$:" + valor + ". Depositado com sucesso!");
        saldo += valor;
    }

    public ContaCorrente(double saldo) {
        super(saldo, TipoConta.CORRENTE);
    }

}
