package arena;

import utils.Input;

public class Arqueiro extends Personagem implements Atacavel {

    //construtor
    public Arqueiro(String nome) {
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

    //APÓS TORNAR -ATACAR- FINAL

    //@Override
    //public void atacar(Personagem alvo){
    //alvo.vida -= 10;
    //Input.msgGui(nome+" dispara!");

}
