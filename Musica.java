public class Musica {
    private String titulo;

    public Musica(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void exibir() {
        System.out.println("🎵 " + titulo);
    }
}