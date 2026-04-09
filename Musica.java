public class Musica {

    private String titulo;
    private String artista;
    private int duracao;
    private String genero;

    public Musica() {}

    public Musica(String titulo, String artista, int duracao, String genero) {
        setTitulo(titulo);
        setArtista(artista);
        setDuracao(duracao);
        setGenero(genero);
    }

    public String getTitulo() { return titulo; }
    public String getArtista() { return artista; }
    public int getDuracao() { return duracao; }
    public String getGenero() { return genero; }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty())
            throw new IllegalArgumentException("Título inválido");
        this.titulo = titulo.trim();
    }

    public void setArtista(String artista) {
        if (artista == null || artista.trim().isEmpty())
            throw new IllegalArgumentException("Artista inválido");
        this.artista = artista.trim();
    }

    public void setDuracao(int duracao) {
        if (duracao <= 0 || duracao >= 3600)
            throw new IllegalArgumentException("Duração inválida");
        this.duracao = duracao;
    }

    public void setGenero(String genero) {
        if (genero == null)
            throw new IllegalArgumentException("Gênero inválido");

        String g = genero.trim().toLowerCase();

        if (!g.equals("pop") &&
            !g.equals("rock") &&
            !g.equals("jazz") &&
            !g.equals("eletrônica") &&
            !g.equals("hip-hop") &&
            !g.equals("clássica")) {
            throw new IllegalArgumentException("Gênero inválido");
        }

        this.genero = genero.trim();
    }

    public void exibir() {
        System.out.printf("Título: %s | Artista: %s | Duração: %s | Gênero: %s%n",
                titulo, artista, getDuracaoFormatada(), genero);
    }

    public String getDuracaoFormatada() {
        int min = duracao / 60;
        int seg = duracao % 60;
        return String.format("%d:%02d", min, seg);
    }

    public boolean contemTitulo(String busca) {
        return titulo.toLowerCase().contains(busca.toLowerCase());
    }

    public boolean contemArtista(String busca) {
        return artista.toLowerCase().contains(busca.toLowerCase());
    }
}