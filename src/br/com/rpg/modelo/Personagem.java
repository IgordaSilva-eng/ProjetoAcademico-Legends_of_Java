package br.com.rpg.modelo;

public abstract class Personagem {
    // Atributos protegidos
    protected String nome;
    protected int nivel;
    protected int vida;
    protected int vidaMaxima;
    protected int mana;
    protected int manaMaxima;
    protected int ataque;
    protected int defesa;
    protected int experiencia;

    // Construtor conforme especificação
    public Personagem(String nome, int vida, int mana, int ataque, int defesa) {
        this.nome = nome;
        this.nivel = 1;
        this.experiencia = 0;
        this.vidaMaxima = vida;
        this.manaMaxima = mana;
        this.vida = vida;
        this.mana = mana;
        this.ataque = ataque;
        this.defesa = defesa;
    }

    // --- MÉTODOS CONCRETOS ---

    public void exibirStatus() {
        System.out.println("\n------------------------------");
        System.out.println("Status de " + nome + " [" + getTipo() + "]");
        System.out.println("Nível: " + nivel + " | EXP: " + experiencia + "/100");
        System.out.println("PV: " + vida + "/" + vidaMaxima);
        System.out.println("PM: " + mana + "/" + manaMaxima);
        System.out.println("ATQ: " + ataque + " | DEF: " + defesa);
        System.out.println("------------------------------");
    }

    public boolean receberDano(int dano) {
        // Cálculo: dano real = dano - (defesa / 2)
        int danoReal = Math.max(0, dano - (defesa / 2));
        this.vida = Math.max(0, this.vida - danoReal);
        System.out.println(nome + " recebeu " + danoReal + " de dano!");

        return !estaVivo(); // Retorna true se o personagem morreu
    }

    public void curar(int quantidade) {
        this.vida = Math.min(this.vida + quantidade, this.vidaMaxima);
        System.out.println(nome + " foi curado. Vida atual: " + vida);
    }

    public void ganharExperiencia(int exp) {
        this.experiencia += exp;
        System.out.println(nome + " ganhou " + exp + " de experiência.");
        if (this.experiencia >= 100) {
            subirNivel();
        }
    }

    protected void subirNivel() {
        this.nivel++;
        this.experiencia = 0;

        // Aumento de atributos conforme exigência
        this.vidaMaxima += 20;
        this.manaMaxima += 10;
        this.ataque += 5;
        this.defesa += 3;

        // Restaura vida e mana ao máximo
        this.vida = this.vidaMaxima;
        this.mana = this.manaMaxima;

        System.out.println("\n✨ LEVEL UP! " + nome + " subiu para o nível " + nivel + "! ✨");
    }

    public boolean estaVivo() {
        return this.vida > 0;
    }

    // --- MÉTODOS ABSTRATOS  ---

    public abstract void atacar(Personagem alvo);
    public abstract void usarHabilidadeEspecial(Personagem alvo);
    public abstract String getTipo();

    // Getters necessários para a Main
    public String getNome() { return nome; }
}
