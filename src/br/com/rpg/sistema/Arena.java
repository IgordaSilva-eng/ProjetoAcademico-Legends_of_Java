package br.com.rpg.sistema;

import br.com.rpg.modelo.Personagem;
import java.util.ArrayList;

public class Arena {

    public static void batalhar(Personagem p1, Personagem p2) {
        System.out.println("\n" + "=".repeat(20));
        System.out.println("⚔️ BATALHA: " + p1.getNome() + " vs " + p2.getNome());
        System.out.println("=".repeat(20) + "\n");

        while (p1.estaVivo() && p2.estaVivo()) {
            p1.atacar(p2);
            if (p2.estaVivo()) {
                p2.atacar(p1);
            }
            p1.exibirStatus();
            p2.exibirStatus();
        }

        Personagem vencedor = p1.estaVivo() ? p1 : p2;
        System.out.println("\n🏆 O vencedor é: " + vencedor.getNome() + "!");
    }

    public static void torneio(ArrayList<Personagem> participantes) {
        if (participantes.size() < 2) {
            System.out.println("Participantes insuficientes para o torneio!");
            return;
        }

        while (participantes.size() > 1) {
            // Pega os dois primeiros da lista para lutar
            Personagem p1 = participantes.get(0);
            Personagem p2 = participantes.get(1);

            batalhar(p1, p2);

            // Remove o perdedor e cura o vencedor
            if (p1.estaVivo()) {
                participantes.remove(p2);
                p1.curar(9999);
            } else {
                participantes.remove(p1);
                p2.curar(9999);
            }
        }

        System.out.println("\n👑 CAMPEÃO DO TORNEIO: " + participantes.get(0).getNome());
    }
}