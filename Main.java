import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private static ArrayList<Musica> musicas = new ArrayList<>();
    private static Usuario usuarioLogado = null;
    private static int anunciosExibidos = 0;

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
                    case 1:
                        criarNovoUsuario(sc);
                        break;
                    case 2:
                        fazerLogin(sc);
                        break;
                    case 3:
                        listarUsuarios();
                        break;
                    case 0:
                        System.out.println("Saindo...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } else {
                exibirMenuUsuario();
                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {
                    case 1:
                        reproduzirMusica(sc);
                        break;
                    case 2:
                        exibirHistorico();
                        break;
                    case 3:
                        criarPlaylist(sc);
                        break;
                    case 4:
                        if (usuarioLogado instanceof UsuarioFree) {
                            fazerUpgrade(sc);
                        } else {
                            baixarMusica(sc);
                        }
                        break;
                    case 5:
                        if (usuarioLogado instanceof UsuarioPremium) {
                            ((UsuarioPremium) usuarioLogado).listarMusicasBaixadas();
                        } else {
                            exibirPlaylistsAutomaticas(sc);
                        }
                        break;
                    case 6:
                        exibirEstatisticas();
                        break;
                    case 0:
                        usuarioLogado = null;
                        System.out.println("Logout realizado.");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            }
        } while (opcao != 0);

        sc.close();
        System.out.println("Fim do programa.");
    }

    private static void inicializarMusicas() {
        musicas.add(new Musica("Bohemian Rhapsody"));
        musicas.add(new Musica("Imagine"));
        musicas.add(new Musica("Stairway to Heaven"));
        musicas.add(new Musica("Hotel California"));
        musicas.add(new Musica("Hey Jude"));
        musicas.add(new Musica("Let It Be"));
        musicas.add(new Musica("Yesterday"));
        musicas.add(new Musica("Blackbird"));
        musicas.add(new Musica("Eleanor Rigby"));
        musicas.add(new Musica("Twist and Shout"));
        musicas.add(new Musica("Help!"));
        musicas.add(new Musica("I Want to Hold Your Hand"));

        usuarios.add(new UsuarioFree("Ana", "ana@email.com"));
        usuarios.add(new UsuarioPremium("Carlos", "carlos@email.com", "Anual"));
        usuarios.add(new UsuarioFree("João", "joao@email.com"));

        Usuario u = new UsuarioFree("Teste", "teste@email.com"); // Upcasting: UsuarioFree para Usuario
        if (u instanceof UsuarioFree) {
            UsuarioFree uf = (UsuarioFree) u; // Downcasting: Usuario para UsuarioFree
            uf.criarPlaylist("Teste Playlist");
        }

        Usuario[] usuariosArray = new Usuario[3]; // Array polimórfico
        usuariosArray[0] = new UsuarioFree("Free1", "free1@email.com");
        usuariosArray[1] = new UsuarioPremium("Premium1", "premium1@email.com", "Mensal");
        usuariosArray[2] = new UsuarioFree("Free2", "free2@email.com");

        for (Usuario usuario : usuariosArray) {
            usuario.reproduzirMusica(musicas.get(0)); // Polimorfismo em ação
        }

        // Simular algumas reproduções para as estatísticas
        for (int i = 0; i < 80; i++) {
            usuarios.get(0).reproduzirMusica(musicas.get(i % musicas.size()));
            if (i < 70) {
                usuarios.get(1).reproduzirMusica(musicas.get(i % musicas.size()));
            }
        }
        for (int i = 0; i < 26; i++) {
            usuarios.get(2).reproduzirMusica(musicas.get(i % musicas.size()));
        }
    }

    private static void exibirMenuPrincipal() {
        System.out.println("Sistema Multi-Usuário");
        System.out.println("=== SISTEMA DE STREAMING ===");
        System.out.println("1. Criar novo usuário");
        System.out.println("2. Login");
        System.out.println("3. Listar usuários");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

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

        Usuario usuario;

        if (tipo == 1) {
            usuario = new UsuarioFree(nome, email);
            System.out.println("\n✅ Conta Free criada com sucesso!");
        } else {
            System.out.println("\nEscolha o plano Premium:");
            System.out.println("1. Mensal (R$ 19,90)");
            System.out.println("2. Anual (R$ 199,00)");
            System.out.println("3. Familiar (R$ 29,90)");
            System.out.print("Escolha: ");
            int plano = sc.nextInt();
        sc.nextLine();
            String planoStr;
            if (plano == 1) {
                planoStr = "Mensal";
            } else if (plano == 2) {
                planoStr = "Anual";
            } else if (plano == 3) {
                planoStr = "Familiar";
            } else {
                planoStr = "Mensal";
            }

            usuario = new UsuarioPremium(nome, email, planoStr);
            System.out.println("\n✅ Conta Premium criada com sucesso!");
        }

        usuarios.add(usuario);
    }

    private static void fazerLogin(Scanner sc) {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        System.out.println("\nUsuários cadastrados:");
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario u = usuarios.get(i);
            String tipo = (u instanceof UsuarioPremium) ? "Premium" : "Free";
            System.out.println((i + 1) + ". " + u.getNome() + " (" + tipo + ")");
        }

        System.out.print("Escolha o usuário: ");
        int escolha = sc.nextInt();
        sc.nextLine();

        if (escolha >= 1 && escolha <= usuarios.size()) {
            usuarioLogado = usuarios.get(escolha - 1);
            System.out.println("✅ Login realizado: " + usuarioLogado.getNome());
        } else {
            System.out.println("Opção inválida!");
        }
    }

    private static void listarUsuarios() {
        System.out.println("\n--- USUÁRIOS CADASTRADOS ---");
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        for (Usuario u : usuarios) {
            String tipo = (u instanceof UsuarioPremium) ? "Premium" : "Free";
            System.out.println("- " + u.getNome() + " (" + tipo + ")");
        }
    }

    private static void exibirMenuUsuario() {
        System.out.println("\n=== MENU USUÁRIO: " + usuarioLogado.getNome() + " ===");
        System.out.println("1. Reproduzir música");
        System.out.println("2. Ver histórico");
        System.out.println("3. Criar playlist");
        if (usuarioLogado instanceof UsuarioFree) {
            System.out.println("4. 💎 Fazer upgrade para Premium");
            System.out.println("5. Playlists automáticas");
            System.out.println("6. Estatísticas do sistema");
        } else {
            System.out.println("4. Baixar música");
            System.out.println("5. Ver músicas baixadas");
            System.out.println("6. Estatísticas do sistema");
        }
        System.out.println("0. Logout");
        System.out.print("Escolha: ");
    }

    private static void reproduzirMusica(Scanner sc) {
        System.out.println("\nMúsicas disponíveis:");
        for (int i = 0; i < musicas.size(); i++) {
            System.out.println((i + 1) + ". " + musicas.get(i).getTitulo());
        }

        System.out.print("Escolha uma música: ");
        int escolha = sc.nextInt();
        sc.nextLine();

        if (escolha >= 1 && escolha <= musicas.size()) {
            usuarioLogado.reproduzirMusica(musicas.get(escolha - 1));
        } else {
            System.out.println("Opção inválida!");
        }
    }

    private static void exibirHistorico() {
        usuarioLogado.exibirHistorico();
    }

    private static void criarPlaylist(Scanner sc) {
        System.out.print("Nome da playlist: ");
        String nome = sc.nextLine();

        if (usuarioLogado instanceof UsuarioFree) {
            ((UsuarioFree) usuarioLogado).criarPlaylist(nome);
        } else {
            usuarioLogado.getPlaylists().add(new Playlist(nome));
            System.out.println("✅ Playlist criada!");
        }
    }

    private static void fazerUpgrade(Scanner sc) {
        System.out.println("\n💎 Fazendo upgrade para Premium...");

        System.out.println("Escolha o plano:");
        System.out.println("1. Mensal (R$ 19,90)");
        System.out.println("2. Anual (R$ 199,00)");
        System.out.println("3. Familiar (R$ 29,90)");
        System.out.print("Escolha: ");
        int plano = sc.nextInt();
        sc.nextLine();

        String planoStr;
        if (plano == 1) {
            planoStr = "Mensal";
        } else if (plano == 2) {
            planoStr = "Anual";
        } else if (plano == 3) {
            planoStr = "Familiar";
        } else {
            planoStr = "Mensal";
        }

        UsuarioPremium novoPremium = new UsuarioPremium(usuarioLogado.getNome(), usuarioLogado.getEmail(), planoStr);
        novoPremium.getHistoricoReproducao().addAll(usuarioLogado.getHistoricoReproducao());
        novoPremium.getPlaylists().addAll(usuarioLogado.getPlaylists());

        int index = usuarios.indexOf(usuarioLogado);
        usuarios.set(index, novoPremium);
        usuarioLogado = novoPremium;

        System.out.println("\n✅ Upgrade realizado com sucesso!");
    }

    private static void baixarMusica(Scanner sc) {
        System.out.println("\nMúsicas disponíveis:");
        for (int i = 0; i < musicas.size(); i++) {
            System.out.println((i + 1) + ". " + musicas.get(i).getTitulo());
        }

        System.out.print("Escolha uma música para baixar: ");
        int escolha = sc.nextInt();
        sc.nextLine();

        if (escolha >= 1 && escolha <= musicas.size()) {
            ((UsuarioPremium) usuarioLogado).baixarMusica(musicas.get(escolha - 1));
        } else {
            System.out.println("Opção inválida!");
        }
    }

    private static void exibirPlaylistsAutomaticas(Scanner sc) {
        System.out.println("2️⃣ Playlists Automáticas");
        System.out.println("=== PLAYLISTS AUTOMÁTICAS ===");
        System.out.println("1. Top 10 Mais Tocadas");
        System.out.println("2. Recomendadas para Você");
        System.out.println("3. Adicionadas Recentemente");
        System.out.print("Escolha: ");
        int escolha = sc.nextInt();
        sc.nextLine();

        PlaylistAutomatica playlist;
        switch (escolha) {
            case 1:
                System.out.println("🤖 Gerando playlist \"Top 10 Mais Tocadas\"...");
                playlist = new PlaylistAutomatica("Top 10 Mais Tocadas", "top10");
                break;
            case 2:
                System.out.println("🤖 Gerando playlist \"Recomendadas para Você\"...");
                playlist = new PlaylistAutomatica("Recomendadas para Você", "recomendadas");
                break;
            case 3:
                System.out.println("🤖 Gerando playlist \"Adicionadas Recentemente\"...");
                playlist = new PlaylistAutomatica("Adicionadas Recentemente", "recentes");
                break;
            default:
                System.out.println("Opção inválida!");
                return;
        }

        playlist.atualizarMusicas(musicas);
        System.out.println("✅ Playlist criada com " + playlist.getMusicas().size() + " músicas!");
        playlist.exibir();
    }

    private static void exibirEstatisticas() {
        System.out.println("3️⃣ Estatísticas por Tipo de Usuário");
        int totalUsuarios = usuarios.size();
        int freeCount = 0;
        int premiumCount = 0;
        int reproducoesFree = 0;
        int reproducoesPremium = 0;

        for (Usuario u : usuarios) {
            if (u instanceof UsuarioFree) {
                freeCount++;
                reproducoesFree += u.getHistoricoReproducao().size();
            } else if (u instanceof UsuarioPremium) {
                premiumCount++;
                reproducoesPremium += u.getHistoricoReproducao().size();
            }
        }

        int totalReproducoes = reproducoesFree + reproducoesPremium;

        System.out.println("=== ESTATÍSTICAS DO SISTEMA ===");
        System.out.println("Total de usuários: " + totalUsuarios);
        System.out.println("- Free: " + freeCount + " usuários");
        System.out.println("- Premium: " + premiumCount + " usuários");
        System.out.println("Reproduções totais: " + totalReproducoes);
        if (totalReproducoes > 0) {
            System.out.println("- Free: " + reproducoesFree + " reproduções (" + (reproducoesFree * 100 / totalReproducoes) + "%)");
            System.out.println("- Premium: " + reproducoesPremium + " reproduções (" + (reproducoesPremium * 100 / totalReproducoes) + "%)");
        }
        System.out.println("Anúncios exibidos: " + anunciosExibidos);
    }

    public static void incrementarAnuncios() {
        anunciosExibidos++;
    }
}