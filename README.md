# 🎵 Sistema de Streaming de Música

## 📋 Funcionalidades

- **Cadastro e login de usuários** — Free e Premium com comportamentos distintos
- **Reprodução de músicas** — com qualidade normal (Free) ou alta qualidade (Premium)
- **Anúncios automáticos** — exibidos a cada 3 reproduções para usuários Free
- **Sistema de playlists** — criação manual (Free: até 3) e playlists automáticas
- **Downloads offline** — exclusivo para usuários Premium (interface `Baixavel`)
- **Upgrade de plano** — migração de Free para Premium mantendo histórico
- **Histórico de reprodução** — últimas 10 músicas ouvidas
- **Estatísticas do sistema** — usuários, reproduções e anúncios por tipo de conta

---

## 🏗️ Arquitetura

### Estrutura de pacotes

```
src/
└── br/com/streaming/
    ├── modelo/
    │   ├── Usuario.java          ← classe abstrata (base da hierarquia)
    │   ├── UsuarioFree.java      ← herda Usuario, exibe anúncios
    │   ├── UsuarioPremium.java   ← herda Usuario, implementa Baixavel
    │   ├── Musica.java           ← implementa Reproduzivel
    │   ├── Playlist.java         ← implementa Reproduzivel
    │   └── PlaylistAutomatica.java ← herda Playlist
    ├── servico/
    │   ├── Reproduzivel.java     ← interface: reproduzir, pausar, parar
    │   ├── Baixavel.java         ← interface: baixar, remover, verificar
    │   └── GeradorRecomendacoes.java ← playlists automáticas
    ├── util/
    │   ├── FormatadorTempo.java  ← formata segundos em mm:ss
    │   └── Validador.java        ← validações reutilizáveis
    └── principal/
        └── StreamingMusica.java  ← ponto de entrada (main)
```

### Conceitos de POO aplicados

| Conceito | Onde está aplicado |
|---|---|
| **Encapsulamento** | Atributos `private` + getters/setters com validação em `Musica`, `Usuario`, `Playlist` |
| **Herança** | `UsuarioFree extends Usuario`, `UsuarioPremium extends Usuario`, `PlaylistAutomatica extends Playlist` |
| **Polimorfismo** | `reproduzirMusica()` sobrescrito em `UsuarioFree` e `UsuarioPremium`; array `Usuario[]` polimórfico |
| **Classes Abstratas** | `Usuario` — não pode ser instanciada; define `getTipo()`, `podeDownload()`, `exibirBoasVindas()` como abstratos |
| **Interfaces** | `Reproduzivel` → implementada por `Musica` e `Playlist`; `Baixavel` → implementada por `UsuarioPremium` |
| **@Override** | `reproduzirMusica()`, `getTipo()`, `exibirBoasVindas()`, `podeDownload()` nas subclasses |
| **super()** | Construtores de `UsuarioFree` e `UsuarioPremium` chamam `super(nome, email)` |
| **instanceof** | Verificação de tipo no menu para exibir opções corretas por plano |
| **Upcasting** | `Usuario u = new UsuarioFree(...)` — referência do tipo pai aponta para objeto filho |
| **Downcasting** | `UsuarioFree uf = (UsuarioFree) u` — conversão para tipo específico |

---

## 🔌 Interfaces

### `Reproduzivel`
```java
public interface Reproduzivel {
    void reproduzir();
    void pausar();
    void parar();
    int getDuracaoTotal();
}
```
Implementada por: `Musica`, `Playlist`

### `Baixavel`
```java
public interface Baixavel {
    void baixar(Musica musica);
    void removerDownload(Musica musica);
    boolean estaBaixada(Musica musica);
    int getTamanhoBaixados();
}
```
Implementada por: `UsuarioPremium`

---

## 🚀 Como Executar

### Pré-requisito
JDK 11 ou superior instalado.

### Compilar

```bash
# Na raiz do projeto
mkdir -p out
javac -cp src -d out $(find src -name "*.java")
```

### Executar

```bash
java -cp out br.com.streaming.principal.StreamingMusica
```

---

## 👤 Autor

- **Nome:** Jefferson Aparecido Faria de Alencar
- **RA:** 46100440

---

## 📅 Histórico de Checkpoints

| # | Tema |
|---|---|
| CP1 | 🎵 Lógica, Métodos e Arrays |
| CP2 | 🎵 Classes e Objetos |
| CP3 | 🔒 Encapsulamento e Construtores |
| CP4 | 🌳 Herança, Sobrecarga e Sobrescrita |
| CP5 | 🔄 Polimorfismo e Classes Abstratas |
| CP6 | 🎯 Interfaces e Versão Final |
