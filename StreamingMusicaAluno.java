import java.util.ArrayList;
import java.util.Scanner;

public class StreamingMusicaAluno {

    static ArrayList<Musica> musicas = new ArrayList<>();
    static Usuario usuario = new Usuario("Aluno");

    static final String[] GENEROS_VALIDOS = {"Pop", "Rock", "Jazz", "Eletrônica", "Hip-Hop", "Clássica"};

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        adicionarMusicasTeste();

        int opcao;

        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("Até logo!");
    }

    public static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE STREAMING DE MÚSICA ===");
        System.out.println("1. Cadastrar música");
        System.out.println("2. Listar músicas");
        System.out.println("3. Buscar música");
        System.out.println("4. Criar playlist");
        System.out.println("5. Gerenciar playlists");
        System.out.println("6. Estatísticas");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    public static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }

    public static void processarOpcao(int op) {
        switch (op) {
            case 1:
                cadastrarMusica();
                break;
            case 2:
                listarMusicas();
                break;
            case 3:
                buscarMusica();
                break;
            case 4:
                criarPlaylist();
                break;
            case 5:
                gerenciarPlaylists();
                break;
            case 6:
                exibirEstatisticas();
                break;
            case 0:
                break;
            default:
                System.out.println("❌ Inválido!");
        }
    }

    public static void cadastrarMusica() {
        try {
            System.out.print("Título: ");
            String titulo = scanner.nextLine();

            System.out.print("Artista: ");
            String artista = scanner.nextLine();

            System.out.print("Duração: ");
            int duracao = Integer.parseInt(scanner.nextLine());

            for (int i = 0; i < GENEROS_VALIDOS.length; i++) {
                System.out.println((i + 1) + ". " + GENEROS_VALIDOS[i]);
            }

            System.out.print("Gênero: ");
            int g = Integer.parseInt(scanner.nextLine());

            String genero = GENEROS_VALIDOS[g - 1];
            musicas.add(new Musica(titulo, artista, duracao, genero));

            System.out.println("✅ Cadastrado!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static void listarMusicas() {
        if (musicas.isEmpty()) {
            System.out.println("Nenhuma música cadastrada.");
            return;
        }

        for (int i = 0; i < musicas.size(); i++) {
            System.out.print((i + 1) + ". ");
            musicas.get(i).exibir();
        }
    }

    public static void buscarMusica() {
        System.out.print("Buscar: ");
        String termo = scanner.nextLine();

        for (Musica m : musicas) {
            if (m.contemTitulo(termo) || m.contemArtista(termo)) {
                m.exibir();
            }
        }
    }

    public static void criarPlaylist() {
        System.out.print("Nome: ");
        usuario.criarPlaylist(scanner.nextLine());
    }

    public static void gerenciarPlaylists() {
        int op;

        do {
            System.out.println("\n=== GERENCIAR PLAYLISTS ===");
            System.out.println("1. Listar");
            System.out.println("2. Adicionar música");
            System.out.println("3. Remover música");
            System.out.println("4. Ver playlist");
            System.out.println("0. Voltar");

            op = lerOpcao();

            switch (op) {
                case 1:
                    usuario.listarPlaylists();
                    break;
                case 2:
                    adicionarMusicaNaPlaylist();
                    break;
                case 3:
                    removerMusica();
                    break;
                case 4:
                    verPlaylist();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("❌ Inválido!");
            }

        } while (op != 0);
    }

    public static void adicionarMusicaNaPlaylist() {
        usuario.listarPlaylists();
        int p = lerOpcao();

        Playlist pl = usuario.getPlaylist(p);
        if (pl == null) {
            System.out.println("Playlist inválida.");
            return;
        }

        listarMusicas();
        int m = lerOpcao() - 1;

        if (m < 0 || m >= musicas.size()) {
            System.out.println("Música inválida.");
            return;
        }

        pl.adicionarMusica(musicas.get(m));
        System.out.println("✅ Música adicionada!");
    }

    public static void removerMusica() {
        usuario.listarPlaylists();
        Playlist pl = usuario.getPlaylist(lerOpcao());

        if (pl == null) {
            System.out.println("Playlist inválida.");
            return;
        }

        pl.listarMusicas();
        int indice = lerOpcao() - 1;

        try {
            pl.removerMusica(indice);
            System.out.println("✅ Música removida!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static void verPlaylist() {
        usuario.listarPlaylists();
        Playlist pl = usuario.getPlaylist(lerOpcao());

        if (pl != null) {
            pl.listarMusicas();
        }
    }

    public static void exibirEstatisticas() {
        int soma = 0;

        for (Musica m : musicas) {
            soma += m.getDuracao();
        }

        System.out.println("Total músicas: " + musicas.size());
        System.out.println("Tempo total: " + soma + "s");
    }

    public static void adicionarMusicasTeste() {
        musicas.add(new Musica("Bohemian Rhapsody", "Queen", 354, "Rock"));
        musicas.add(new Musica("Billie Jean", "Michael Jackson", 293, "Pop"));
    }
}