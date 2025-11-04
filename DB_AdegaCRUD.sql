-- Criação do banco de dados
CREATE DATABASE IF NOT EXISTS adega;
USE adega;

-- Tabela de usuários
CREATE TABLE IF NOT EXISTS usuarios (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    login VARCHAR(50) NOT NULL UNIQUE,
    senha VARCHAR(150) NOT NULL
);

-- Tabela de fornecedores
CREATE TABLE IF NOT EXISTS fornecedores (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    cnpj VARCHAR(20) NOT NULL UNIQUE,
    telefone VARCHAR(20),
    email VARCHAR(150),
    endereco VARCHAR(255)
);

-- Tabela de vinhos
CREATE TABLE IF NOT EXISTS vinhos (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    preco DECIMAL(10,2) NOT NULL,
    estoque INT NOT NULL,
    id_usuario_cadastro INT,
    FOREIGN KEY (id_usuario_cadastro) REFERENCES usuarios(id) 
        ON DELETE SET NULL 
        ON UPDATE CASCADE
);

-- Tabela de vendas de vinhos
CREATE TABLE IF NOT EXISTS vendas (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    id_vinho INT NOT NULL,
    quantidade INT NOT NULL,
    valor_total DECIMAL(10,2) NOT NULL,
    data_venda DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_vinho) REFERENCES vinhos(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

