import java.util.ArrayList;

public class Playlist {
    private String nome;
    protected ArrayList<Musica> musicas;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Musica> getMusicas() {
        return musicas;
    }

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
    }

    public void exibir() {
        System.out.println("\n📁 Playlist: " + nome);
        for (Musica m : musicas) {
            m.exibir();
        }
    }
}