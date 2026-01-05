package Desafio5;

public class ContaPoupanca extends ContaBancaria{

    @Override
    public void depositar(double valor){
        System.out.println("Valor do depósito: R$:" + valor);
        System.out.println("Percentual da Taxa: 1%");
        valor = valor - (valor * 0.01); //Taxa de 1% aplicado
        System.out.println("Valor de R$:" + valor + ". Depositado!");
        saldo += valor;
    }

    public ContaPoupanca(double saldo) {
        super(saldo, TipoConta.POUPANCA);
    }

}
