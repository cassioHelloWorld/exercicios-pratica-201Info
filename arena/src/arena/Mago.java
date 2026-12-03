package arena;

import utils.Input;

public class Mago extends Personagem {
    //construtor
    public Mago(String nome) {
        super(nome);
    }

    //metodos

    @Override
    public void receberDano(int dano) {
        if (vida - dano > 0) {
            vida -= dano;
        } else {
            vida = 0;
        }

    }

    @Override
    public void habilidadeEspecial() {
        Input.msgGui(nome + "...some!");
    }
}
