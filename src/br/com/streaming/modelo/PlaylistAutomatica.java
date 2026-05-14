package br.com.streaming.modelo;

import java.util.ArrayList;

public class PlaylistAutomatica extends Playlist {

    private String criterio;

    public PlaylistAutomatica(String nome, String criterio) {
        super(nome);
        this.criterio = criterio;
    }

    public String getCriterio() { return criterio; }

    public void atualizarMusicas(ArrayList<Musica> todasMusicas) {
        getMusicas().clear();
        for (int i = 0; i < Math.min(10, todasMusicas.size()); i++) {
            getMusicas().add(todasMusicas.get(i));
        }
        System.out.println("🤖 Playlist '" + getNome() + "' atualizada com "
                + getMusicas().size() + " musicas!");
    }
}
