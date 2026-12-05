package onePieceGame;

public abstract class Personagem {
    //atributos
    protected int vida = 100;
    protected String nome;
    protected double bounty;
    protected boolean lado;
    //lado true = marinha
    //lado false = pirata

    //construtor
    public Personagem(String nome) {
        this.nome = nome;
        this.bounty = 0;
    }

    //metodos
    public void atacar(Personagem alvo) {
        alvo.vida -= 10;
    }

    public void virarPirata() {
    lado = false;
    bounty = bounty * 2;
    }



}
