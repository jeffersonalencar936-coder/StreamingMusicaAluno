package br.com.streaming.modelo;

import br.com.streaming.servico.Baixavel;
import java.util.ArrayList;

public class UsuarioPremium extends Usuario implements Baixavel {

    private String plano;
    private ArrayList<Musica> musicasBaixadas;
    private static final int LIMITE_DOWNLOADS = 100;

    public UsuarioPremium(String nome, String email, String plano) {
        super(nome, email);
        setPlano(plano);
        this.musicasBaixadas = new ArrayList<>();
    }

    @Override
    public String getTipo() {
        return "Premium";
    }

    @Override
    public boolean podeDownload() {
        return true;
    }

    @Override
    public void exibirBoasVindas() {
        System.out.println("🎧 Bem-vindo de volta, " + nome + "! Plano: " + plano);
        System.out.println("   Aproveite qualidade superior e " + LIMITE_DOWNLOADS + " downloads!");
    }

    // Polimorfismo — sobrescreve reproduzirMusica com comportamento Premium
    @Override
    public void reproduzirMusica(Musica musica) {
        System.out.println("🎧 Reproduzindo em ALTA QUALIDADE: " + musica.getTitulo());
        historicoReproducao.add(musica);
    }

    // Implementação da interface Baixavel
    @Override
    public void baixar(Musica musica) {
        if (musicasBaixadas.size() >= LIMITE_DOWNLOADS) {
            System.out.println("❌ Limite de " + LIMITE_DOWNLOADS + " downloads atingido.");
            return;
        }
        if (estaBaixada(musica)) {
            System.out.println("ℹ️  \"" + musica.getTitulo() + "\" ja esta baixada.");
            return;
        }
        musicasBaixadas.add(musica);
        System.out.println("⬇️  Download concluido: " + musica.getTitulo());
    }

    @Override
    public void removerDownload(Musica musica) {
        if (musicasBaixadas.remove(musica)) {
            System.out.println("🗑️  Download removido: " + musica.getTitulo());
        } else {
            System.out.println("❌ Musica nao encontrada nos downloads.");
        }
    }

    @Override
    public boolean estaBaixada(Musica musica) {
        return musicasBaixadas.contains(musica);
    }

    @Override
    public int getTamanhoBaixados() {
        return musicasBaixadas.size();
    }

    // Método original mantido para compatibilidade com o menu
    public void baixarMusica(Musica musica) {
        baixar(musica);
    }

    public void listarMusicasBaixadas() {
        System.out.println("\n--- DOWNLOADS (" + musicasBaixadas.size() + "/" + LIMITE_DOWNLOADS + ") ---");
        if (musicasBaixadas.isEmpty()) {
            System.out.println("Nenhuma musica baixada.");
            return;
        }
        for (Musica m : musicasBaixadas) {
            m.exibir();
        }
    }

    public String getPlano() { return plano; }

    public void setPlano(String plano) {
        if (plano == null || plano.trim().isEmpty())
            throw new IllegalArgumentException("Plano nao pode ser vazio.");
        this.plano = plano.trim();
    }

    public ArrayList<Musica> getMusicasBaixadas() { return musicasBaixadas; }
}
