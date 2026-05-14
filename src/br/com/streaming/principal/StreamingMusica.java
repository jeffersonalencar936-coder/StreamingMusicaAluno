package br.com.streaming.principal;

import br.com.streaming.modelo.*;
import br.com.streaming.servico.GeradorRecomendacoes;
import java.util.ArrayList;
import java.util.Scanner;

public class StreamingMusica {

    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private static ArrayList<Musica> musicas   = new ArrayList<>();
    private static Usuario usuarioLogado       = null;
    private static int anunciosExibidos        = 0;

    public static void main(String[] args) {
        inicializarMusicas();

        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            if (usuarioLogado == null) {
                exibirMenuPrincipal();
                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {
                    case 1: criarNovoUsuario(sc); break;
                    case 2: fazerLogin(sc);        break;
                    case 3: listarUsuarios();      break;
                    case 0: System.out.println("Saindo..."); break;
                    default: System.out.println("Opcao invalida!");
                }
            } else {
                exibirMenuUsuario();
                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {
                    case 1: reproduzirMusica(sc); break;
                    case 2: exibirHistorico();    break;
                    case 3: criarPlaylist(sc);    break;
                    case 4:
                        if (usuarioLogado instanceof UsuarioFree) fazerUpgrade(sc);
                        else baixarMusica(sc);
                        break;
                    case 5:
                        if (usuarioLogado instanceof UsuarioPremium)
                            ((UsuarioPremium) usuarioLogado).listarMusicasBaixadas();
                        else
                            exibirPlaylistsAutomaticas(sc);
                        break;
                    case 6: exibirEstatisticas(); break;
                    case 0:
                        usuarioLogado = null;
                        System.out.println("Logout realizado.");
                        break;
                    default: System.out.println("Opcao invalida!");
                }
            }

            opcao = (opcao == 0 && usuarioLogado == null) ? 0 : -1;
            if (opcao != 0) opcao = -1; // força o loop continuar

        } while (true); // loop encerrado pelo System.exit no case 0 do menu principal
    }

    // ============================================================
    // INICIALIZAÇÃO
    // ============================================================

    private static void inicializarMusicas() {
        // Músicas com artista e duração
        musicas.add(new Musica("Bohemian Rhapsody",       "Queen",         354));
        musicas.add(new Musica("Imagine",                  "John Lennon",   187));
        musicas.add(new Musica("Stairway to Heaven",       "Led Zeppelin",  482));
        musicas.add(new Musica("Hotel California",         "Eagles",        391));
        musicas.add(new Musica("Hey Jude",                 "The Beatles",   431));
        musicas.add(new Musica("Let It Be",                "The Beatles",   243));
        musicas.add(new Musica("Yesterday",                "The Beatles",   125));
        musicas.add(new Musica("Blackbird",                "The Beatles",   138));
        musicas.add(new Musica("Eleanor Rigby",            "The Beatles",   127));
        musicas.add(new Musica("Twist and Shout",          "The Beatles",   155));
        musicas.add(new Musica("Help!",                    "The Beatles",   138));
        musicas.add(new Musica("I Want to Hold Your Hand", "The Beatles",   145));

        // Usuários iniciais
        usuarios.add(new UsuarioFree("Ana",    "ana@email.com"));
        usuarios.add(new UsuarioPremium("Carlos", "carlos@email.com", "Anual"));
        usuarios.add(new UsuarioFree("Joao",   "joao@email.com"));

        // --- Demonstração de polimorfismo com array polimórfico ---
        Usuario[] usuariosArray = new Usuario[3];
        usuariosArray[0] = new UsuarioFree("Free1",    "free1@email.com");
        usuariosArray[1] = new UsuarioPremium("Premium1", "premium1@email.com", "Mensal");
        usuariosArray[2] = new UsuarioFree("Free2",    "free2@email.com");

        System.out.println("\n--- Demonstracao de polimorfismo ---");
        for (Usuario u : usuariosArray) {
            u.exibirBoasVindas();              // polimorfismo em ação
            u.reproduzirMusica(musicas.get(0));
        }

        // --- Demonstração de upcasting e downcasting ---
        Usuario u = new UsuarioFree("Teste", "teste@email.com"); // upcasting
        if (u instanceof UsuarioFree) {
            UsuarioFree uf = (UsuarioFree) u;  // downcasting
            uf.criarPlaylist("Playlist Teste");
        }

        // Simular reproduções para estatísticas
        for (int i = 0; i < 80; i++) {
            usuarios.get(0).reproduzirMusica(musicas.get(i % musicas.size()));
            if (i < 70) usuarios.get(1).reproduzirMusica(musicas.get(i % musicas.size()));
        }
        for (int i = 0; i < 26; i++) {
            usuarios.get(2).reproduzirMusica(musicas.get(i % musicas.size()));
        }
        System.out.println("--- Fim da demonstracao ---\n");
    }

    // ============================================================
    // MENUS
    // ============================================================

    private static void exibirMenuPrincipal() {
        System.out.println("\nSistema Multi-Usuario");
        System.out.println("=== SISTEMA DE STREAMING ===");
        System.out.println("1. Criar novo usuario");
        System.out.println("2. Login");
        System.out.println("3. Listar usuarios");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    private static void exibirMenuUsuario() {
        System.out.println("\n=== MENU USUARIO: " + usuarioLogado.getNome()
                + " [" + usuarioLogado.getTipo() + "] ===");
        System.out.println("1. Reproduzir musica");
        System.out.println("2. Ver historico");
        System.out.println("3. Criar playlist");
        if (usuarioLogado instanceof UsuarioFree) {
            System.out.println("4. Fazer upgrade para Premium");
            System.out.println("5. Playlists automaticas");
        } else {
            System.out.println("4. Baixar musica");
            System.out.println("5. Ver musicas baixadas");
        }
        System.out.println("6. Estatisticas do sistema");
        System.out.println("0. Logout");
        System.out.print("Escolha: ");
    }

    // ============================================================
    // AÇÕES
    // ============================================================

    private static void criarNovoUsuario(Scanner sc) {
        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite seu email: ");
        String email = sc.nextLine();

        System.out.println("\nEscolha o tipo de conta:");
        System.out.println("1. Free (Gratuito)");
        System.out.println("2. Premium (Pago)");
        System.out.print("Escolha: ");
        int tipo = sc.nextInt();
        sc.nextLine();

        try {
            if (tipo == 1) {
                usuarios.add(new UsuarioFree(nome, email));
                System.out.println("\n✅ Conta Free criada com sucesso!");
            } else {
                String planoStr = escolherPlano(sc);
                usuarios.add(new UsuarioPremium(nome, email, planoStr));
                System.out.println("\n✅ Conta Premium (" + planoStr + ") criada com sucesso!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
    }

    private static String escolherPlano(Scanner sc) {
        System.out.println("\nEscolha o plano Premium:");
        System.out.println("1. Mensal  (R$ 19,90)");
        System.out.println("2. Anual   (R$ 199,00)");
        System.out.println("3. Familiar (R$ 29,90)");
        System.out.print("Escolha: ");
        int plano = sc.nextInt();
        sc.nextLine();
        if (plano == 2) return "Anual";
        if (plano == 3) return "Familiar";
        return "Mensal";
    }

    private static void fazerLogin(Scanner sc) {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuario cadastrado.");
            return;
        }
        System.out.println("\nUsuarios cadastrados:");
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println((i + 1) + ". " + usuarios.get(i));
        }
        System.out.print("Escolha o usuario: ");
        int escolha = sc.nextInt();
        sc.nextLine();

        if (escolha >= 1 && escolha <= usuarios.size()) {
            usuarioLogado = usuarios.get(escolha - 1);
            usuarioLogado.exibirBoasVindas();
        } else {
            System.out.println("Opcao invalida!");
        }
    }

    private static void listarUsuarios() {
        System.out.println("\n--- USUARIOS CADASTRADOS ---");
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuario cadastrado.");
            return;
        }
        for (Usuario u : usuarios) {
            System.out.println("- " + u);
        }
    }

    private static void reproduzirMusica(Scanner sc) {
        System.out.println("\nMusicas disponiveis:");
        for (int i = 0; i < musicas.size(); i++) {
            System.out.println((i + 1) + ". " + musicas.get(i));
        }
        System.out.print("Escolha uma musica: ");
        int escolha = sc.nextInt();
        sc.nextLine();

        if (escolha >= 1 && escolha <= musicas.size()) {
            usuarioLogado.reproduzirMusica(musicas.get(escolha - 1));
        } else {
            System.out.println("Opcao invalida!");
        }
    }

    private static void exibirHistorico() {
        usuarioLogado.exibirHistorico();
    }

    private static void criarPlaylist(Scanner sc) {
        System.out.print("Nome da playlist: ");
        String nome = sc.nextLine();

        try {
            if (usuarioLogado instanceof UsuarioFree) {
                ((UsuarioFree) usuarioLogado).criarPlaylist(nome);
            } else {
                usuarioLogado.getPlaylists().add(new Playlist(nome));
                System.out.println("✅ Playlist \"" + nome + "\" criada!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
    }

    private static void fazerUpgrade(Scanner sc) {
        System.out.println("\n💎 Fazendo upgrade para Premium...");
        String planoStr = escolherPlano(sc);

        UsuarioPremium novoPremium = new UsuarioPremium(
                usuarioLogado.getNome(), usuarioLogado.getEmail(), planoStr);
        novoPremium.getHistoricoReproducao().addAll(usuarioLogado.getHistoricoReproducao());
        novoPremium.getPlaylists().addAll(usuarioLogado.getPlaylists());

        int index = usuarios.indexOf(usuarioLogado);
        usuarios.set(index, novoPremium);
        usuarioLogado = novoPremium;

        System.out.println("\n✅ Upgrade para Premium (" + planoStr + ") realizado!");
    }

    private static void baixarMusica(Scanner sc) {
        System.out.println("\nMusicas disponiveis:");
        for (int i = 0; i < musicas.size(); i++) {
            System.out.println((i + 1) + ". " + musicas.get(i));
        }
        System.out.print("Escolha uma musica para baixar: ");
        int escolha = sc.nextInt();
        sc.nextLine();

        if (escolha >= 1 && escolha <= musicas.size()) {
            ((UsuarioPremium) usuarioLogado).baixarMusica(musicas.get(escolha - 1));
        } else {
            System.out.println("Opcao invalida!");
        }
    }

    private static void exibirPlaylistsAutomaticas(Scanner sc) {
        System.out.println("=== PLAYLISTS AUTOMATICAS ===");
        System.out.println("1. Top 10 Mais Tocadas");
        System.out.println("2. Recomendadas para Voce");
        System.out.println("3. Adicionadas Recentemente");
        System.out.print("Escolha: ");
        int escolha = sc.nextInt();
        sc.nextLine();

        ArrayList<Musica> lista;
        String nomePlaylist;

        switch (escolha) {
            case 1:
                lista = GeradorRecomendacoes.gerarTop10(musicas);
                nomePlaylist = "Top 10 Mais Tocadas";
                break;
            case 2:
                lista = GeradorRecomendacoes.gerarRecomendadas(musicas);
                nomePlaylist = "Recomendadas para Voce";
                break;
            case 3:
                lista = GeradorRecomendacoes.gerarRecentes(musicas);
                nomePlaylist = "Adicionadas Recentemente";
                break;
            default:
                System.out.println("Opcao invalida!");
                return;
        }

        System.out.println("🤖 Gerando playlist \"" + nomePlaylist + "\"...");
        PlaylistAutomatica playlist = new PlaylistAutomatica(nomePlaylist, "auto");
        playlist.atualizarMusicas(lista);
        playlist.exibir();
    }

    private static void exibirEstatisticas() {
        int freeCount = 0, premiumCount = 0;
        int reproducoesFree = 0, reproducoesPremium = 0;

        for (Usuario u : usuarios) {
            if (u instanceof UsuarioPremium) {
                premiumCount++;
                reproducoesPremium += u.getHistoricoReproducao().size();
            } else {
                freeCount++;
                reproducoesFree += u.getHistoricoReproducao().size();
            }
        }

        int total = reproducoesFree + reproducoesPremium;
        System.out.println("\n=== ESTATISTICAS DO SISTEMA ===");
        System.out.println("Total de usuarios: " + usuarios.size());
        System.out.println("- Free:    " + freeCount    + " usuarios");
        System.out.println("- Premium: " + premiumCount + " usuarios");
        System.out.println("Reproducoes totais: " + total);
        if (total > 0) {
            System.out.println("- Free:    " + reproducoesFree    + " (" + (reproducoesFree    * 100 / total) + "%)");
            System.out.println("- Premium: " + reproducoesPremium + " (" + (reproducoesPremium * 100 / total) + "%)");
        }
        System.out.println("Anuncios exibidos: " + anunciosExibidos);
    }

    public static void incrementarAnuncios() {
        anunciosExibidos++;
    }
}
