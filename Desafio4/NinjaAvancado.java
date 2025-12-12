package Desafio4;

public class NinjaAvancado extends NinjaBásico implements Ninja{

    String especialidade;

    @Override
    public void mostrarInformacoes(){
        System.out.println("====================");
        System.out.println("======== INFORMAÇÕES BASE NINJA ========");
        System.out.println("Nome do ninja: " + nome);
        System.out.println("Idade do ninja: " + idade);
        System.out.println("Aldeia do ninja: " + aldeia);
        System.out.println("Tipo de Habilidade do Ninja: " + tipoHabilidade);
        System.out.println("====================");
    }

    public void executarHabilidadeEspecial (){
        System.out.println("Eu estou executando minha habilidade especial: " + especialidade);
    }

    public NinjaAvancado(String nome, int idade, String aldeia, String habilidade, TipoHabilidade tipoHabilidade, String especialidade) {
        super(nome, idade, aldeia, habilidade, tipoHabilidade);
        this.especialidade = especialidade;
    }
}
