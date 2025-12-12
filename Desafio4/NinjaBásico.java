package Desafio4;

public class NinjaBásico implements Ninja{

    String nome;
    int idade;
    String aldeia;
    String habilidade;
    TipoHabilidade tipoHabilidade;

    public void mostrarInformacoes(){
        System.out.println("====================");
        System.out.println("======== INFORMAÇÕES BASE NINJA ========");
        System.out.println("Nome do ninja: " + nome);
        System.out.println("Idade do ninja: " + idade);
        System.out.println("Aldeia do ninja: " + aldeia);
        System.out.println("Tipo de Habilidade do Ninja: " + tipoHabilidade);
        System.out.println("====================");
    }

    public void executarHabilidade (){
        System.out.println("Eu estou executando minha habilidade: " + habilidade );
    }

    public NinjaBásico(String nome, int idade, String aldeia, String habilidade, TipoHabilidade tipoHabilidade) {
        this.nome = nome;
        this.idade = idade;
        this.aldeia = aldeia;
        this.habilidade = habilidade;
        this.tipoHabilidade = tipoHabilidade;
    }
}
