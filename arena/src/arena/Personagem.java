package arena;

import utils.Input;

public class Personagem {
    //atributos
    protected String nome;
    protected int vida = 100;

    //construtor
    public Personagem(String nome) {
        this.nome = nome;
    }

    //metodos
    public void atacar(Personagem alvo){
        Input.msgGui(nome+" ataca");
        alvo.vida -= 10;
    }
    public void receberDano(int dano) {
        vida = vida - dano;
    }

    //sets e gets

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }
}