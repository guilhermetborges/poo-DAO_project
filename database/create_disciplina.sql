CREATE DATABASE IF NOT EXISTS poo2_dao;

USE poo2_dao;

CREATE TABLE IF NOT EXISTS disciplina (
    id_disciplina INT NOT NULL AUTO_INCREMENT,
    nome_disciplina VARCHAR(60) NOT NULL,
    carga_horaria INT NOT NULL,
    PRIMARY KEY (id_disciplina)
);
