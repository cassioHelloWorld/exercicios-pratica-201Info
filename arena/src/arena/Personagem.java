package arena;

import utils.Input;

public abstract class Personagem {
    //atributos
    protected String nome;
    protected int vida = 100;
    public static int total = 0;
    public final int id;

    //construtor
    public Personagem(String nome) {
        this.nome = nome;
        total += 1;
        this.id = total;
    }


    //metodos
    public final void atacar(Personagem alvo) {
        Input.msgGui(nome + " ataca");
        alvo.vida -= 10;
    }

    public void receberDano(int dano) {
        vida = vida - dano;
    }

    public void habilidadeEspecial() {


    }
    //sets e gets

    public int getId() {
        return id;
    }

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