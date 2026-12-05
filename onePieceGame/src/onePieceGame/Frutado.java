package onePieceGame;

public class Frutado extends Personagem {
    //construtor
    public Frutado(String nome) {
        super(nome);
        vida = 50;
    }

    //atributos
    private String akumanomi;

    //metodos
    @Override
    public void atacar(Personagem alvo){
        alvo.vida -= 30;
    }

}
