import java.util.ArrayList;

public class Usuario {

    private String nome;
    private ArrayList<Playlist> playlists;

    public Usuario() {
        this.playlists = new ArrayList<>();
    }

    public Usuario(String nome) {
        this();
        setNome(nome);
    }

    public String getNome() { return nome; }
    public ArrayList<Playlist> getPlaylists() { return playlists; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome inválido");
        this.nome = nome.trim();
    }

    public void criarPlaylist(String nomePlaylist) {
        Playlist nova = new Playlist(nomePlaylist);
        adicionarPlaylist(nova);
        System.out.println("✅ Playlist criada!");
    }

    public void adicionarPlaylist(Playlist p) {
        if (p == null)
            throw new IllegalArgumentException("Playlist não pode ser null");
        playlists.add(p);
    }

    public Playlist getPlaylist(int indice) {
        if (indice >= 0 && indice < playlists.size()) {
            return playlists.get(indice);
        }
        return null;
    }

    public void listarPlaylists() {
        if (playlists.isEmpty()) {
            System.out.println("Nenhuma playlist.");
            return;
        }

        for (int i = 0; i < playlists.size(); i++) {
            System.out.println(i + " - " + playlists.get(i).getNome());
        }
    }
}