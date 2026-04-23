import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== BEM-VINDO AO STREAMING ===");

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite seu email: ");
        String email = sc.nextLine();

        System.out.println("\nEscolha o tipo de conta:");
        System.out.println("1. Free (Gratuito)");
        System.out.println("2. Premium (Pago)");
        System.out.print("Escolha: ");
        int tipo = sc.nextInt();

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

            usuario = new UsuarioPremium(nome, email, "Plano " + plano);
            System.out.println("\n✅ Conta Premium criada com sucesso!");
        }

        Musica m1 = new Musica("Bohemian Rhapsody");
        Musica m2 = new Musica("Imagine");

        int opcao;

        do {

            if (usuario instanceof UsuarioFree) {

                System.out.println("\n=== MENU FREE ===");
                System.out.println("1. Reproduzir música");
                System.out.println("2. Ver histórico");
                System.out.println("3. Criar playlist (máx. 3)");
                System.out.println("4. 💎 Fazer upgrade para Premium");
                System.out.println("0. Sair");
                System.out.print("Escolha: ");
                opcao = sc.nextInt();

                UsuarioFree u = (UsuarioFree) usuario;

                switch (opcao) {

                    case 1:
                        u.reproduzirMusica(m1);
                        break;

                    case 2:
                        u.exibirHistorico();
                        break;

                    case 3:
                        u.criarPlaylist("Minha Playlist");
                        break;

                    case 4:
                        System.out.println("\n💎 Fazendo upgrade para Premium...");

                        System.out.println("Escolha o plano:");
                        System.out.println("1. Mensal (R$ 19,90)");
                        System.out.println("2. Anual (R$ 199,00)");
                        System.out.println("3. Familiar (R$ 29,90)");
                        System.out.print("Escolha: ");
                        int plano = sc.nextInt();

                        // CRIA NOVO USUÁRIO PREMIUM reaproveitando dados
                        usuario = new UsuarioPremium(nome, email, "Plano " + plano);

                        System.out.println("\n✅ Upgrade realizado com sucesso!");
                        break;

                    case 0:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }
            }

            else {

                System.out.println("\n=== MENU PREMIUM ===");
                System.out.println("1. Reproduzir música (Alta Qualidade)");
                System.out.println("2. Ver histórico");
                System.out.println("3. Criar playlist (ilimitado)");
                System.out.println("4. Baixar música");
                System.out.println("5. Ver músicas baixadas");
                System.out.println("0. Sair");
                System.out.print("Escolha: ");
                opcao = sc.nextInt();

                UsuarioPremium p = (UsuarioPremium) usuario;

                switch (opcao) {

                    case 1:
                        p.reproduzirMusica(m1);
                        break;

                    case 2:
                        p.exibirHistorico();
                        break;

                    case 3:
                        System.out.println("📁 Playlist criada com sucesso!");
                        break;

                    case 4:
                        p.baixarMusica(m2);
                        break;

                    case 5:
                        p.listarMusicasBaixadas();
                        break;

                    case 0:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }
            }

        } while (opcao != 0);

        sc.close();
        System.out.println("Fim do programa.");
    }
}