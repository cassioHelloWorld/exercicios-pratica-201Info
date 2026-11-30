package arena;

import utils.Input;

public class Curandeira extends Personagem {

    // construtor

    public Curandeira(String nome) {
        super(nome);
    }

    //metodos

    @Override
    public void atacar(Personagem alvo) {
        super.atacar(alvo);
        Input.msgGui("... e cura");
    }
}
