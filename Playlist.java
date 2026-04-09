import java.util.ArrayList;

public class Playlist {

    private String nome;
    private ArrayList<Musica> musicas;

    public Playlist() {
        this.musicas = new ArrayList<>();
    }

    public Playlist(String nome) {
        this();
        setNome(nome);
    }

    public String getNome() { return nome; }
    public ArrayList<Musica> getMusicas() { return musicas; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome inválido");
        this.nome = nome.trim();
    }

    public void adicionarMusica(Musica m) {
        if (m == null)
            throw new IllegalArgumentException("Música não pode ser null");
        musicas.add(m);
    }

    public void removerMusica(int indice) {
        if (indice < 0 || indice >= musicas.size())
            throw new IndexOutOfBoundsException("Índice inválido");
        musicas.remove(indice);
    }

    public void listarMusicas() {
        if (musicas.isEmpty()) {
            System.out.println("Playlist vazia.");
            return;
        }

        for (int i = 0; i < musicas.size(); i++) {
            System.out.print((i + 1) + ". ");
            musicas.get(i).exibir();
        }
    }
}