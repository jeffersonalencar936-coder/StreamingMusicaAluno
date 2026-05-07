# Sistema de Streaming de Música

Este projeto implementa um sistema de streaming de música com funcionalidades de usuários Free e Premium, playlists, e estatísticas.

## Funcionalidades

- **Sistema Multi-Usuário**: Criar usuários, login, listar usuários.
- **Polimorfismo**: Usuários Free e Premium com comportamentos diferentes.
- **Playlists Automáticas**: Top 10, recomendadas, recentes.
- **Estatísticas**: Contagem de usuários por tipo, reproduções, anúncios.

## Como Executar

1. Certifique-se de ter o JDK instalado.
2. Compile os arquivos: `javac *.java`
3. Execute: `java Main`

## Exemplo de Execução

```
=== SISTEMA DE STREAMING ===
1. Criar novo usuário
2. Login
3. Listar usuários
0. Sair

Escolha: 2

Usuários cadastrados:
1. Ana (Free)
2. Carlos (Premium)
3. João (Free)

Escolha o usuário: 2
✅ Login realizado: Carlos (Premium)

=== MENU USUÁRIO: Carlos ===
1. Reproduzir música
2. Ver histórico
3. Criar playlist
4. Baixar música
5. Ver músicas baixadas
6. Estatísticas do sistema
0. Logout

Escolha: 5

--- DOWNLOADS ---

Escolha: 6

3️⃣ Estatísticas por Tipo de Usuário
=== ESTATÍSTICAS DO SISTEMA ===
Total de usuários: 5
- Free: 3 usuários
- Premium: 2 usuários
Reproduções totais: 150
- Free: 80 reproduções (53%)
- Premium: 70 reproduções (47%)
Anúncios exibidos: 26
```

## Estrutura do Projeto

- `Main.java`: Classe principal com menus e lógica do sistema.
- `Usuario.java`: Classe base para usuários.
- `UsuarioFree.java`: Usuário gratuito com anúncios e limite de playlists.
- `UsuarioPremium.java`: Usuário pago com downloads e alta qualidade.
- `Musica.java`: Representa uma música.
- `Playlist.java`: Classe base para playlists.
- `PlaylistAutomatica.java`: Playlists geradas automaticamente.

## Conceitos Utilizados

- **@Override**: Sobrescrita de métodos em subclasses.
- **Polimorfismo**: Métodos com comportamentos diferentes em classes derivadas.
- **Casting (Upcasting e Downcasting)**: Conversão entre tipos de referência.
- **instanceof**: Verificação do tipo de objeto em tempo de execução.
- **Arrays e Listas Polimórficas**: Coleções contendo objetos de tipos diferentes relacionados.
- **Classes Abstratas**: Classe Usuario é abstrata, não pode ser instanciada diretamente.
- **Métodos Abstratos**: getTipo() é abstrato e implementado pelas subclasses.
- **Diferença entre Classes Concretas e Abstratas**: Classes concretas (UsuarioFree, UsuarioPremium) podem ser instanciadas; abstratas (Usuario) servem como base.