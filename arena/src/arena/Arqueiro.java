package arena;

import utils.Input;

public class Arqueiro extends Personagem {

    //construtor
    public Arqueiro(String nome) {
        super(nome);
    }

    //metodos
    @Override
    public void atacar(Personagem alvo){
        alvo.vida -= 10;
        Input.msgGui(nome+" dispara!");
    }
}
