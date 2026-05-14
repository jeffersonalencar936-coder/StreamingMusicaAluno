package br.com.streaming.modelo;

import br.com.streaming.principal.StreamingMusica;

public class UsuarioFree extends Usuario {

    private static final int MAX_PLAYLISTS = 3;
    private int contadorReproducoes;

    public UsuarioFree(String nome, String email) {
        super(nome, email);
        this.contadorReproducoes = 0;
    }

    @Override
    public String getTipo() {
        return "Free";
    }

    @Override
    public boolean podeDownload() {
        return false;
    }

    @Override
    public void exibirBoasVindas() {
        System.out.println("👋 Bem-vindo, " + nome + "! Voce esta no plano Free.");
        System.out.println("   Faca upgrade para Premium e tenha downloads e qualidade superior!");
    }

    @Override
    public void reproduzirMusica(Musica musica) {
        contadorReproducoes++;
        if (contadorReproducoes % 3 == 0) {
            exibirAnuncio();
        }
        super.reproduzirMusica(musica);
    }

    public void criarPlaylist(String nome) {
        if (playlists.size() >= MAX_PLAYLISTS) {
            System.out.println("❌ Limite de " + MAX_PLAYLISTS + " playlists atingido! Faca upgrade para Premium.");
            return;
        }
        playlists.add(new Playlist(nome));
        System.out.println("✅ Playlist \"" + nome + "\" criada! ("
                + playlists.size() + "/" + MAX_PLAYLISTS + ")");
    }

    private void exibirAnuncio() {
        System.out.println("\n📢 ANUNCIO: Assine Premium e ouça sem interrupcoes!\n");
        StreamingMusica.incrementarAnuncios();
    }

    public int getContadorReproducoes() { return contadorReproducoes; }
}
