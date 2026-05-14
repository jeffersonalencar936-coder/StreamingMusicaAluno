package br.com.streaming.modelo;

import br.com.streaming.servico.Reproduzivel;
import br.com.streaming.util.FormatadorTempo;

public class Musica implements Reproduzivel {

    private String titulo;
    private String artista;
    private int duracaoSegundos;
    private boolean tocando;
    private boolean pausada;

    // Construtor completo
    public Musica(String titulo, String artista, int duracaoSegundos) {
        setTitulo(titulo);
        setArtista(artista);
        setDuracaoSegundos(duracaoSegundos);
        this.tocando = false;
        this.pausada = false;
    }

    // Construtor simplificado — compatível com o código original do aluno
    public Musica(String titulo) {
        this(titulo, "Artista Desconhecido", 180);
    }

    // Implementação da interface Reproduzivel
    @Override
    public void reproduzir() {
        tocando = true;
        pausada = false;
        System.out.println("▶  Reproduzindo: " + titulo + " — " + artista
                + " [" + FormatadorTempo.formatar(duracaoSegundos) + "]");
    }

    @Override
    public void pausar() {
        if (!tocando) {
            System.out.println("❌ Nenhuma musica tocando.");
            return;
        }
        pausada = true;
        tocando = false;
        System.out.println("⏸  Pausado: " + titulo);
    }

    @Override
    public void parar() {
        tocando = false;
        pausada = false;
        System.out.println("⏹  Parado: " + titulo);
    }

    @Override
    public int getDuracaoTotal() {
        return duracaoSegundos;
    }

    // Exibição simples — mantida do projeto original
    public void exibir() {
        System.out.println("🎵 " + titulo + " — " + artista
                + " (" + FormatadorTempo.formatar(duracaoSegundos) + ")");
    }

    // Getters e Setters com encapsulamento
    public String getTitulo() { return titulo; }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty())
            throw new IllegalArgumentException("Titulo nao pode ser vazio.");
        this.titulo = titulo.trim();
    }

    public String getArtista() { return artista; }

    public void setArtista(String artista) {
        if (artista == null || artista.trim().isEmpty())
            throw new IllegalArgumentException("Artista nao pode ser vazio.");
        this.artista = artista.trim();
    }

    public int getDuracaoSegundos() { return duracaoSegundos; }

    public void setDuracaoSegundos(int duracao) {
        if (duracao <= 0)
            throw new IllegalArgumentException("Duracao deve ser maior que zero.");
        this.duracaoSegundos = duracao;
    }

    public boolean isTocando() { return tocando; }
    public boolean isPausada() { return pausada; }

    @Override
    public String toString() {
        return titulo + " — " + artista + " [" + FormatadorTempo.formatar(duracaoSegundos) + "]";
    }
}
