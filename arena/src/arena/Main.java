package arena;

import utils.Input;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        //listando equipe
        List<Personagem> equipe = List.of(
                new Arqueiro("Lang less"),
                new Curandeira("Merlin"),
                new Guerreira("Sherra")
        );

        //instanciando alvo
        Personagem alvo = new Personagem("Noob");

        //atacando todos
        for(Personagem p: equipe){
            p.atacar(alvo);
        }

        //mostrar vida
        Input.msgGui("A vida do alvo eh "+alvo.getVida());

        //teste atividade

        //esta compila!
        //Personagem p = new Curandeira("ana");

        //esta da erro!
        //Curandeira c = new Personagem ("Ana");
    }
}
