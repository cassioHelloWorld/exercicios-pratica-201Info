package arena;

import utils.Input;

public class Mago extends Personagem {
    //construtor
    public Mago(String nome) {
        super(nome);
    }

    //sobrescrevendo metodos
    @Override
    public void habilidadeEspecial(){
        Input.msgGui(nome+"...some!");
    }
}
