package Desafio4;

import static Desafio4.TipoHabilidade.Katon;
import static Desafio4.TipoHabilidade.Taijutso;

public class Main {

    static void main() {

        NinjaBásico ninjaBasico1 = new NinjaBásico("Hinata", 18, "Aldeia da Folha", "Ataque com Kunai", Taijutso);

        NinjaAvancado ninjaAvancado1 = new NinjaAvancado("Sasuke", 19, "Aldeia da folha", "Ataque com fogo", Katon, "Sharigam");

        ninjaBasico1.mostrarInformacoes();
        ninjaBasico1.executarHabilidade();

        ninjaAvancado1.mostrarInformacoes();
        ninjaAvancado1.executarHabilidade();
        ninjaAvancado1.executarHabilidadeEspecial();

    }
}
