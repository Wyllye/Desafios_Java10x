package Desafio3;

public class Ninja {

    String nome;
    int idade;
    String missao;
    String nivelDificuldadeMissao;
    String statusMissao;


    public void mostrarInformacoes() {
        System.out.println("------------------------------------");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Missão: " + missao);
        System.out.println("Nivel de Dificuldade da Missão: " + nivelDificuldadeMissao);
        System.out.println("Status da Missão: " + statusMissao);
        System.out.println("------------------------------------");
    }
}
