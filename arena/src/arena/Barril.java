package arena;

public class Barril implements Atacavel {
    //atributos do barril
    private int resistencia = 50;

    //implementando metodos da interface
    @Override
    public void receberDano(int dano) {
        if (dano - resistencia > 0) {
            resistencia = -dano;
        } else {
            resistencia = 0;
        }
    }

    //regenerando barril
    public void regenerar(int vida) {
        if (vida + resistencia <= 50) {
            resistencia += vida;
        } else {
            resistencia = vida;
        }
    }
}
