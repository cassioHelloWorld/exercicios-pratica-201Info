package arena;

import utils.Input;

public class Main {
    public static void main(String[] args) {

        //instanciando guerreira
        Guerreira g1 = new Guerreira("sherra");

        //chamando metodos
        g1.receberDano(20);
        g1.defender();

        //verificando vida
        Input.msgGui("Vida:"+g1.getVida() + "");
    }
}
