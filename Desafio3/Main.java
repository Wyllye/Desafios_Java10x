package Desafio3;

public class Main {

    static void main() {

        Ninja Kiba = new Ninja();
        Kiba.nome = "Kiba";
        Kiba.idade = 17;
        Kiba.missao = "Escolta ninja";
        Kiba.statusMissao = "em andamento";
        Kiba.nivelDificuldadeMissao = "E";
        Kiba.mostrarInformacoes();

        Uchiha Sasuke = new Uchiha();
        Sasuke.nome = "Sasuke Uchiha";
        Sasuke.idade = 18;
        Sasuke.missao = "Matar um certo alguém";
        Sasuke.statusMissao = "Não iniciada... Carregando ódio";
        Sasuke.nivelDificuldadeMissao = "SSS";
        Sasuke.halidadeEspecial = "Sharingan";
        Sasuke.mostrarInformacoes();




    }
}
