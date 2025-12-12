package Desafio3;

public class Uchiha extends Ninja{

    String halidadeEspecial;


    public void mostrarHabilidadeEspecial (){
        System.out.println("Halidade especial: " + halidadeEspecial);
    }

    @Override
    public void mostrarInformacoes() {
        System.out.println("------------------------------------");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Missão: " + missao);
        System.out.println("Nivel de Dificuldade da Missão: " + nivelDificuldadeMissao);
        System.out.println("Status da Missão: " + statusMissao);
        mostrarHabilidadeEspecial();
        System.out.println("------------------------------------");
    }
}
