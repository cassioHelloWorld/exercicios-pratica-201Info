package godofwar;

import utils.Input;

public class Guerreira extends Personagem {
    //atributos
    private int escudo;

    //construtor
    public Guerreira(String nome) {
        super(nome);
        this.escudo = 3;
    }

    //metodos
    public void defender(){
        this.escudo -= 1;
        Input.msgGui(nome+" defende!");
    }

    //set e get
    public int getEscudo() {
        return escudo;
    }
}
