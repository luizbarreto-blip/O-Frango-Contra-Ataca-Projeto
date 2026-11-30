# 🐔 O Frango Contra-Ataca

**Um RPG de sobrevivência ambientado em um supermercado durante o turno da noite!**

## 👥 Integrantes

- Luiz Guilherme
- Carla Cristina
- Ana Vitória

## 📖 Sobre o projeto

O Frango Contra-Ataca é um jogo de RPG desenvolvido em Java, no qual um frango congelado ganha vida e precisa enfrentar os perigos de um supermercado durante a madrugada.

Durante sua jornada, o protagonista encontra produtos e objetos que ganharam vida e se tornaram inimigos. O jogador precisa sobreviver aos combates, administrar seus recursos e derrotar todos os adversários para vencer.

O projeto foi desenvolvido como atividade acadêmica, com o objetivo de aplicar conceitos de Programação Orientada a Objetos, integração com banco de dados e utilização de ferramentas de desenvolvimento colaborativo.

## 🎮 Funcionalidades implementadas

- Criação do personagem jogável com nome e pontos de vida.
- Sistema de combate por turnos.
- Ataques normais e especiais.
- Sistema de energia para utilização do Tempero Especial.
- Sistema de cura utilizando o Kit de Emergência.
- Inimigos com diferentes atributos e comportamentos.
- Controle de vida dos personagens e inimigos.
- Remoção de inimigos derrotados da lista de combate.
- Condições de vitória e derrota.
- Progressão entre diferentes batalhas.

### 🌶️ Mecânica especial: Tempero Especial

O protagonista possui uma habilidade especial chamada **Tempero Especial**.

Ao vencer combates, o personagem recebe energia, que pode ser acumulada e utilizada para executar um ataque especial.

- Custo: 30 pontos de energia.
- Dano: 30 pontos.

### 🩹 Sistema de cura

O jogador também possui um Kit de Emergência, que permite recuperar 30 pontos de vida.

- Cada batalha permite utilizar um kit.
- O kit é restaurado no início de uma nova batalha.
- Não é possível utilizar o kit com a vida completa ou quando o personagem está derrotado.

## 👾 Personagens e inimigos

| Personagem | Vida | Ataque |
|---|---:|---:|
| Frango | 100 | 15 |
| Cenoura Mutante | 30 | 8 |
| Carrinho Maluco | 60 | 12 |
| Gerente | 100 | 15 |

O ataque especial do Frango causa 30 pontos de dano e consome 30 pontos de energia.

## 🛠️ Tecnologias utilizadas

- **Java:** desenvolvimento da lógica e dos sistemas do jogo.
- **MySQL:** gerenciamento e armazenamento dos dados.
- **MySQL Workbench:** criação e administração do banco de dados.
- **IntelliJ IDEA:** ambiente de desenvolvimento Java.
- **Git e GitHub:** controle de versão e colaboração entre integrantes.

## 🏗️ Estrutura do projeto

O código-fonte está organizado em pacotes para separar as responsabilidades de cada parte do jogo.

```text
src/
└── mercado/
    ├── combate/
    │   └── Combate.java
    │
    ├── inimigos/
    │   ├── Inimigo.java
    │   ├── CenouraMutante.java
    │   ├── CarrinhoMaluco.java
    │   └── Gerente.java
    │
    ├── jogo/
    │   └── Jogo.java
    │
    ├── personagens/
    │   ├── Personagem.java
    │   └── Frango.java
    │
    └── Main.java
```

### Organização dos pacotes

- **combate:** contém a lógica responsável pelos confrontos.
- **inimigos:** reúne a classe-base dos inimigos e suas implementações específicas.
- **jogo:** controla o fluxo principal e a progressão do jogo.
- **personagens:** contém as classes relacionadas aos personagens.
- **Main.java:** ponto de entrada da aplicação.

## 🗄️ Banco de dados

O projeto utiliza o MySQL para estruturar e armazenar informações relacionadas aos jogadores, inimigos e partidas.

O banco de dados se chama `frango_contra_ataca` e possui quatro tabelas:

| Tabela | Responsabilidade |
|---|---|
| `jogador` | Armazena os dados dos jogadores. |
| `inimigo` | Armazena os atributos dos inimigos. |
| `partida` | Registra informações e o estado das partidas. |
| `partida_inimigo` | Relaciona os inimigos às partidas e registra seus estados individuais. |

O script de criação e configuração do banco está disponível na pasta `sql/`.

**Status da integração:** a estrutura do banco de dados já foi criada e validada no MySQL Workbench. A conexão entre Java e MySQL e a implementação da persistência das partidas ainda estão em desenvolvimento.

## 🚀 Como executar

O projeto está em desenvolvimento e sua configuração de execução será documentada após a finalização da estrutura de dependências e da integração com o banco de dados.

## 📌 Estado atual do desenvolvimento

- [x] Estrutura inicial do projeto Java.
- [x] Organização das classes em pacotes.
- [x] Implementação do sistema de combate.
- [x] Implementação dos inimigos.
- [x] Implementação da mecânica especial.
- [x] Implementação do sistema de cura.
- [x] Criação da estrutura do banco de dados.
- [ ] Integração entre Java e MySQL.
- [ ] Salvamento e recuperação de partidas.
- [ ] Testes finais e validação.
- [ ] Finalização da documentação.

## 🤖 Utilização de inteligência artificial

Ferramentas de inteligência artificial foram utilizadas como apoio durante o desenvolvimento, especialmente para esclarecimento de conceitos, identificação de problemas e sugestões de implementação.

As interações relevantes, decisões tomadas pelos integrantes e testes realizados estão documentados no arquivo `IA_LOG.md`.

---

**Projeto acadêmico desenvolvido em equipe para aplicação prática de Programação Orientada a Objetos, banco de dados e desenvolvimento colaborativo.**
