package ProjetoArena;

public class Personagem {
    private String nome;
    private int nivel;
    private int vida;
    private int vidaInicial;
    private int defesa;

    public Personagem(String nome, int nivel, int vidaInicial, int defesa) {
        this.nome = nome;
        this.nivel = nivel;
        this.vidaInicial = vidaInicial;
        this.vida = vidaInicial;
        this.defesa = defesa;
    }

    public String getNome() {
        return nome;
    }

    public int getNivel() {
        return nivel;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaInicial() {
        return vidaInicial;
    }

    public int getDefesa() {
        return defesa;
    }

    public int calcularDano() {
        return 0;
    }

    public void receberDano(int dano) {
        if (dano > 0) {
            this.vida = this.vida - dano;
            if (this.vida < 0) {
                this.vida = 0;
            }
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " | " + nome + " | Nível: " + nivel + " | Vida: " + vida + "/" + vidaInicial
                + " | Defesa: " + defesa;
    }
}
