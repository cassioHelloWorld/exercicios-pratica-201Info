package arena;

import utils.Input;

public class Curandeira extends Personagem implements Atacavel {

    // construtor

    public Curandeira(String nome) {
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
    //public void atacar(Personagem alvo) {
    //super.atacar(alvo);
    //Input.msgGui("... e cura");

}
