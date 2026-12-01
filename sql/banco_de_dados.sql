CREATE DATABASE IF NOT EXISTS frango_contra_ataca;

USE frango_contra_ataca;


-- TABELA JOGADOR
CREATE TABLE jogador (
    id_jogador INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL
);


-- TABELA INIMIGO
CREATE TABLE inimigo (
    id_inimigo INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    vida INT NOT NULL,
    ataque INT NOT NULL
);


-- TABELA PARTIDA
CREATE TABLE partida (
    id_partida INT AUTO_INCREMENT PRIMARY KEY,
    id_jogador INT NOT NULL,
    vida_jogador INT NOT NULL DEFAULT 100,
    energia INT NOT NULL DEFAULT 0,
    kit_disponivel BOOLEAN NOT NULL DEFAULT TRUE,
    resultado VARCHAR(20),
    pontuacao INT DEFAULT 0,
    data_partida DATETIME DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (id_jogador)
        REFERENCES jogador(id_jogador)
);


-- TABELA PARTIDA_INIMIGO
CREATE TABLE partida_inimigo (
    id_partida_inimigo INT AUTO_INCREMENT PRIMARY KEY,
    id_partida INT NOT NULL,
    id_inimigo INT NOT NULL,
    vida_atual INT NOT NULL,
    ordem INT NOT NULL,
    derrotado BOOLEAN NOT NULL DEFAULT FALSE,

    FOREIGN KEY (id_partida)
        REFERENCES partida(id_partida),

    FOREIGN KEY (id_inimigo)
        REFERENCES inimigo(id_inimigo),

    UNIQUE (id_partida, id_inimigo),
    UNIQUE (id_partida, ordem)
);


-- CADASTRO DOS INIMIGOS
INSERT INTO inimigo (nome, tipo, vida, ataque)
VALUES
('Cenoura Mutante', 'Alimento', 30, 8),
('Carrinho Maluco', 'Carrinho', 60, 12),
('Gerente', 'Chefe', 100, 15);


-- CONSULTAS PARA VERIFICAR OS DADOS
SELECT * FROM jogador;
SELECT * FROM inimigo;
SELECT * FROM partida;
SELECT * FROM partida_inimigo;
