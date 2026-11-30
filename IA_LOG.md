# Registro de Uso de Inteligência Artificial

Este documento registra as principais interações com ferramentas de inteligência artificial durante o desenvolvimento do projeto **O Frango Contra-Ataca**.

As ferramentas de IA foram utilizadas como apoio para planejamento, esclarecimento de conceitos, organização do código, identificação de problemas e documentação. As sugestões foram analisadas pelos integrantes antes de serem aplicadas.

---

## Registro 01 — Planejamento e criação do jogo

**Problema encontrado:**  
O grupo precisava definir uma ideia criativa para o RPG e escolher um nome para o projeto.

**Prompt utilizado (resumido):**  
"Ajude-nos a criar ideias criativas e diferentes para um jogo RPG de acordo com os requisitos da avaliação."

**Sugestão da IA:**  
A IA apresentou diferentes conceitos de jogos e ajudou a desenvolver a ideia de um supermercado onde produtos e objetos ganham vida.

**Decisão do grupo:**  
O grupo escolheu desenvolver o projeto O Frango Contra-Ataca, com um frango congelado como protagonista.

**Teste realizado:**  
A ideia foi analisada em relação aos requisitos da atividade e utilizada como base para o planejamento do jogo.

---

## Registro 02 — Planejamento das classes e estrutura POO

**Problema encontrado:**  
O grupo precisava organizar as classes do jogo e definir suas responsabilidades antes de implementar o código.

**Prompt utilizado (resumido):**  
"Como organizar as classes de um RPG em Java utilizando programação orientada a objetos, herança, encapsulamento e polimorfismo?"

**Sugestão da IA:**  
A IA sugeriu uma estrutura com classes-base para personagens e inimigos, classes específicas para os personagens e uma classe responsável pelo combate.

**Decisão do grupo:**  
O grupo adotou a organização sugerida e desenvolveu classes como Personagem, Frango, Inimigo, CenouraMutante, CarrinhoMaluco e Gerente.

**Teste realizado:**  
As classes foram implementadas e o funcionamento do sistema de combate foi verificado durante a execução do jogo.

---

## Registro 03 — Implementação do sistema de cura

**Problema encontrado:**  
O jogo precisava de uma mecânica que permitisse recuperar pontos de vida durante os combates, sem tornar a cura ilimitada.

**Prompt utilizado (resumido):**  
"Ajude a implementar um sistema de cura com um kit de emergência que restaura vida e pode ser utilizado apenas uma vez por batalha."

**Sugestão da IA:**  
A IA sugeriu adicionar um método de cura ao personagem e controlar a disponibilidade do kit por meio de uma variável booleana.

**Decisão do grupo:**  
Foi adotado o sistema de Kit de Emergência, que recupera 30 pontos de vida e é restaurado no início de cada batalha.

**Teste realizado:**  
O código foi integrado ao sistema de combate e enviado ao repositório. A validação dos diferentes casos de uso deve ser registrada nos testes finais.

---

## Registro 04 — Organização do projeto e GitHub

**Problema encontrado:**  
O projeto precisava de uma estrutura mais organizada para facilitar a manutenção do código e o trabalho em equipe.

**Prompt utilizado (resumido):**  
"Como organizar os arquivos Java em pacotes no IntelliJ IDEA e manter essa estrutura corretamente no GitHub?"

**Sugestão da IA:**  
A IA orientou a separação das classes em pacotes de acordo com suas responsabilidades, além de explicar como realizar commits e enviar as alterações ao GitHub.

**Decisão do grupo:**  
O grupo organizou o projeto nos pacotes combate, inimigos, jogo e personagens, mantendo a classe Main na estrutura principal.

**Teste realizado:**  
A estrutura foi conferida no IntelliJ IDEA e as alterações foram enviadas ao repositório remoto.

---

## Registro 05 — Estruturação do banco de dados

**Problema encontrado:**  
O banco de dados inicial precisava ser revisado para armazenar informações dos jogadores, inimigos e partidas, incluindo o estado individual dos inimigos em cada partida.

**Prompt utilizado (resumido):**  
"Analise nosso script SQL e indique melhorias para permitir o armazenamento do estado das partidas e o relacionamento entre jogadores, partidas e inimigos."

**Sugestão da IA:**  
A IA recomendou adicionar informações de vida, energia e disponibilidade do kit à tabela partida, além de criar a tabela partida_inimigo para relacionar os inimigos às partidas.

**Decisão do grupo:**  
O grupo atualizou a estrutura do banco, mantendo as tabelas jogador, inimigo e partida e acrescentando partida_inimigo.

**Teste realizado:**  
O script foi executado no MySQL Workbench. Foram conferidas as colunas, as três chaves estrangeiras e os índices únicos da tabela partida_inimigo.

---

## Registro 06 — Revisão da documentação

**Problema encontrado:**  
O README precisava apresentar melhor o funcionamento do jogo, a organização dos arquivos, as tecnologias utilizadas e a situação atual do desenvolvimento.

**Prompt utilizado (resumido):**  
"Analise nosso README e ajude a atualizá-lo de acordo com as funcionalidades já implementadas e com o estado atual do projeto."

**Sugestão da IA:**  
A IA propôs uma documentação mais completa, organizada em seções sobre o jogo, funcionalidades, tecnologias, estrutura do projeto, banco de dados e andamento do desenvolvimento.

**Decisão do grupo:**  
Foi preparada uma nova versão do README, mantendo separadas as funcionalidades já implementadas das etapas ainda pendentes.

**Teste realizado:**  
A versão atualizada foi preparada para substituir o conteúdo anterior no GitHub. A conferência final da documentação deve ser realizada após a publicação.

---

**Observação:** Os registros descrevem o uso de IA como ferramenta de apoio. As decisões de implementação e validação são responsabilidade dos integrantes do grupo.
