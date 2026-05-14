package br.com.streaming.modelo;

import br.com.streaming.servico.Reproduzivel;
import br.com.streaming.util.FormatadorTempo;
import java.util.ArrayList;

public class Playlist implements Reproduzivel {

    private String nome;
    protected ArrayList<Musica> musicas;
    private int indiceAtual;
    private boolean tocando;

    public Playlist(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome da playlist nao pode ser vazio.");
        this.nome = nome.trim();
        this.musicas = new ArrayList<>();
        this.indiceAtual = 0;
        this.tocando = false;
    }

    public void adicionarMusica(Musica musica) {
        if (musica == null)
            throw new IllegalArgumentException("Musica nao pode ser nula.");
        musicas.add(musica);
        System.out.println("✓ \"" + musica.getTitulo() + "\" adicionada a playlist \"" + nome + "\"");
    }

    public void removerMusica(Musica musica) {
        if (musicas.remove(musica)) {
            System.out.println("✓ \"" + musica.getTitulo() + "\" removida da playlist.");
        } else {
            System.out.println("❌ Musica nao encontrada na playlist.");
        }
    }

    // Implementação da interface Reproduzivel
    @Override
    public void reproduzir() {
        if (musicas.isEmpty()) {
            System.out.println("❌ Playlist \"" + nome + "\" esta vazia.");
            return;
        }
        tocando = true;
        System.out.println("▶  Reproduzindo playlist: " + nome
                + " (" + musicas.size() + " musicas)");
        musicas.get(indiceAtual).reproduzir();
    }

    @Override
    public void pausar() {
        if (!tocando) {
            System.out.println("❌ Playlist nao esta tocando.");
            return;
        }
        tocando = false;
        System.out.println("⏸  Playlist pausada: " + nome);
    }

    @Override
    public void parar() {
        tocando = false;
        indiceAtual = 0;
        System.out.println("⏹  Playlist parada: " + nome);
    }

    @Override
    public int getDuracaoTotal() {
        int total = 0;
        for (Musica m : musicas) total += m.getDuracaoSegundos();
        return total;
    }

    public void exibir() {
        System.out.println("\n📁 Playlist: " + nome
                + " | " + musicas.size() + " musicas"
                + " | " + FormatadorTempo.formatar(getDuracaoTotal()) + " total");
        for (int i = 0; i < musicas.size(); i++) {
            System.out.println("   " + (i + 1) + ". " + musicas.get(i));
        }
    }

    public String getNome() { return nome; }
    public ArrayList<Musica> getMusicas() { return musicas; }
    public int getTotalMusicas() { return musicas.size(); }
}
