package br.com.streaming.modelo;

import java.util.ArrayList;

public abstract class Usuario {

    protected String nome;
    protected String email;
    protected ArrayList<Playlist> playlists;
    protected ArrayList<Musica> historicoReproducao;

    public Usuario(String nome, String email) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome nao pode ser vazio.");
        if (email == null || !email.contains("@"))
            throw new IllegalArgumentException("Email invalido.");
        this.nome = nome.trim();
        this.email = email.trim();
        this.playlists = new ArrayList<>();
        this.historicoReproducao = new ArrayList<>();
    }

    // Métodos abstratos — cada subclasse implementa do seu jeito
    public abstract String getTipo();
    public abstract boolean podeDownload();
    public abstract void exibirBoasVindas();

    // Método concreto — igual para todos os usuários (herança)
    public void reproduzirMusica(Musica musica) {
        System.out.println("🎵 Reproduzindo: " + musica.getTitulo());
        historicoReproducao.add(musica);
    }

    // Sobrecarga de método (overload) — mesmo nome, parâmetro diferente
    public void reproduzirMusica(String titulo) {
        System.out.println("🔍 Buscando musica: " + titulo);
    }

    public void exibirHistorico() {
        System.out.println("\n--- HISTORICO de " + nome + " ---");
        if (historicoReproducao.isEmpty()) {
            System.out.println("Vazio.");
            return;
        }
        int limite = Math.min(10, historicoReproducao.size());
        for (int i = historicoReproducao.size() - 1;
             i >= historicoReproducao.size() - limite; i--) {
            historicoReproducao.get(i).exibir();
        }
    }

    // Getters e Setters com encapsulamento
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public ArrayList<Playlist> getPlaylists() { return playlists; }
    public ArrayList<Musica> getHistoricoReproducao() { return historicoReproducao; }

    @Override
    public String toString() {
        return nome + " (" + getTipo() + ") — " + email;
    }
}
