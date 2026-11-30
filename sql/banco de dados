
CREATE DATABASE frango_contra_ataca;

USE frango_contra_ataca;



USE frango_contra_ataca;

CREATE TABLE jogador (
    id_jogador INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    vida INT NOT NULL DEFAULT 100
);

CREATE TABLE inimigo (
    id_inimigo INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    vida INT NOT NULL,
    ataque INT NOT NULL
);

CREATE TABLE partida (
    id_partida INT AUTO_INCREMENT PRIMARY KEY,
    id_jogador INT NOT NULL,
    resultado VARCHAR(20),
    pontuacao INT DEFAULT 0,
    data_partida DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_jogador)
        REFERENCES jogador(id_jogador)
);



INSERT INTO inimigo (nome, tipo, vida, ataque)
VALUES
('Carrinho Maldito', 'Carrinho', 60, 15),
('Cenoura Mutante', 'Alimento', 40, 10),
('Gerente', 'Chefe', 100, 20);


SELECT * FROM jogador;
SELECT * FROM inimigo;
SELECT * FROM partida;


INSERT INTO jogador (nome, vida)
VALUES ('Funcionário', 100);

SELECT * FROM jogador;


SELECT * FROM jogador;
SELECT * FROM inimigo;
SELECT * FROM partida;


