package br.senac.sp.batalha;

public class Jogador {
    private String nome;
    private int vida;
    private int ataque;
    private int defesa;

    public Jogador(String nome, int vida, int ataque, int defesa) {
        this.vida = vida;
        this.ataque = ataque;
        this.defesa = defesa;
        this.nome = nome;
    }


    public String atacar(Jogador inimigo){
        double sorte = Math.random();
        int Dano = 0;
            if(sorte >= 0.9) {
                Dano = (ataque*2) - inimigo.defesa;
                inimigo.receberDano(Dano);
                return nome + " ATACOU COM ATAQUE CRITICO O INIMIGO " + inimigo.nome + " DANDO " + Dano + " DE DANO!!! ";
            }
        Dano = ataque - inimigo.defesa;
        inimigo.receberDano(Dano);
        return nome + " ATACOU O INIMIGO " + inimigo.nome + " DANDO " + Dano + " DE DANO!!! ";
    }

    public void receberDano(int dano){
        this.vida -= dano;
        if (this.vida <= 0){
            this.vida = 0;
        }

    }


    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefesa() {
        return defesa;
    }
}
