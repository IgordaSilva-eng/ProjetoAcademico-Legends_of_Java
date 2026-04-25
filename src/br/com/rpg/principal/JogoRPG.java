package br.com.rpg.principal;

import br.com.rpg.modelo.*;
import br.com.rpg.sistema.Arena;
import java.util.ArrayList;

public class JogoRPG {
    public static void main(String[] args) {
        // --- 1. CRIAÇÃO DE PERSONAGENS ---
        Personagem g1 = new Guerreiro("Aragorn");
        Personagem m1 = new Mago("Gandalf");
        Personagem a1 = new Arqueiro("Legolas");

        // --- 2. DEMONSTRAÇÃO DE POLIMORFISMO ---
        ArrayList<Personagem> grupo = new ArrayList<>();
        grupo.add(g1);
        grupo.add(m1);
        grupo.add(a1);

        exibirTitulo("STATUS INICIAL DO GRUPO");
        for (Personagem p : grupo) {
            p.exibirStatus(); // Polimorfismo: cada classe exibe seu tipo e status
        }

        // --- 3. TESTE DE HABILIDADES E MÉTODOS EXCLUSIVOS ---
        exibirTitulo("HABILIDADES ESPECIAIS");
        g1.usarHabilidadeEspecial(m1);
        m1.usarHabilidadeEspecial(a1);
        a1.usarHabilidadeEspecial(g1);

        System.out.println("\n--- Métodos Exclusivos ---");
        // Demonstração de regeneração de mana (Exclusivo Mago)
        if (m1 instanceof Mago) {
            ((Mago) m1).regenerarMana(30);
        }
        // Demonstração de recarga de flechas (Exclusivo Arqueiro)
        if (a1 instanceof Arqueiro) {
            ((Arqueiro) a1).recarregarFlechas(15);
        }

        // --- 4. SISTEMA DE EXPERIÊNCIA E LEVEL UP ---
        exibirTitulo("SISTEMA DE EVOLUÇÃO (EXP)");
        for (Personagem p : grupo) {
            System.out.println(p.getNome() + " treinou arduamente!");
            p.ganharExperiencia(150); // Deve disparar o subirNivel()
        }

        // --- 5. BATALHA INDIVIDUAL ---
        exibirTitulo("DUELO: GUERREIRO VS MAGO");
        Arena.batalhar(g1, m1); // Uso do sistema de batalha da Arena

        // --- 6. TORNEIO FINAL ---
        exibirTitulo("GRANDE TORNEIO DE LEGENDS OF JAVA");
        ArrayList<Personagem> competidores = new ArrayList<>();
        competidores.add(new Guerreiro("Thorin"));
        competidores.add(new Mago("Saruman"));
        competidores.add(new Arqueiro("Robin Hood"));
        competidores.add(new Guerreiro("Lancelot"));

        // Arena.torneio gerencia as eliminações e declara o campeão
        Arena.torneio(competidores);
    }

    static void exibirTitulo(String titulo) {
        System.out.println("\n╔" + "═".repeat(34) + "╗");
        System.out.printf("║ %-32s ║%n", titulo);
        System.out.println("╚" + "═".repeat(34) + "╝");
    }
}