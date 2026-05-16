-- ============================================================
-- SISTEMA UNIPÃO — Etapa 2
-- Arquivo: 01_estrutura.sql
-- Descrição: Criação do banco de dados e de todas as tabelas.
-- Execute este script ANTES do script de dados fictícios.
-- ============================================================

CREATE DATABASE IF NOT EXISTS unipao
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE unipao;

-- ------------------------------------------------------------
-- Tabela: clientes
-- Armazena os clientes da padaria.
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS clientes (
    id             INT          NOT NULL AUTO_INCREMENT,
    nome           VARCHAR(100) NOT NULL,
    cpf            VARCHAR(14)  NOT NULL,
    telefone       VARCHAR(20),
    endereco       VARCHAR(200),
    data_cadastro  DATE         NOT NULL DEFAULT (CURRENT_DATE),
    CONSTRAINT pk_clientes    PRIMARY KEY (id),
    CONSTRAINT uq_cliente_cpf UNIQUE      (cpf)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------------------------------------
-- Tabela: funcionarios
-- Armazena os funcionários da padaria.
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS funcionarios (
    id                INT          NOT NULL AUTO_INCREMENT,
    nome              VARCHAR(100) NOT NULL,
    cpf               VARCHAR(14)  NOT NULL,
    telefone          VARCHAR(20),
    cargo             VARCHAR(50)  NOT NULL,
    salario           DECIMAL(10,2) NOT NULL CHECK (salario >= 0),
    data_contratacao  DATE         NOT NULL DEFAULT (CURRENT_DATE),
    CONSTRAINT pk_funcionarios    PRIMARY KEY (id),
    CONSTRAINT uq_funcionario_cpf UNIQUE      (cpf)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------------------------------------
-- Tabela: fornecedores
-- Armazena os fornecedores (empresas, com CNPJ).
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS fornecedores (
    id            INT          NOT NULL AUTO_INCREMENT,
    nome_empresa  VARCHAR(100) NOT NULL,
    cnpj          VARCHAR(18)  NOT NULL,
    telefone      VARCHAR(20),
    tipo_produto  VARCHAR(50),
    CONSTRAINT pk_fornecedores    PRIMARY KEY (id),
    CONSTRAINT uq_fornecedor_cnpj UNIQUE      (cnpj)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------------------------------------
-- Tabela: produtos
-- Armazena os produtos disponíveis na padaria.
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS produtos (
    id                  INT           NOT NULL AUTO_INCREMENT,
    nome                VARCHAR(100)  NOT NULL,
    preco               DECIMAL(10,2) NOT NULL CHECK (preco >= 0),
    quantidade_estoque  INT           NOT NULL DEFAULT 0 CHECK (quantidade_estoque >= 0),
    categoria           VARCHAR(50),
    CONSTRAINT pk_produtos PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------------------------------------
-- Tabela: vendas
-- Cabeçalho de cada venda realizada.
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS vendas (
    id               INT           NOT NULL AUTO_INCREMENT,
    data_venda       DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    id_cliente       INT,                          -- NULL = consumidor final
    id_funcionario   INT           NOT NULL,
    status_pagamento VARCHAR(20)   NOT NULL DEFAULT 'PENDENTE',
    forma_pagamento  VARCHAR(50),
    total            DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    CONSTRAINT pk_vendas         PRIMARY KEY (id),
    CONSTRAINT fk_venda_cliente  FOREIGN KEY (id_cliente)
        REFERENCES clientes(id) ON DELETE SET NULL,
    CONSTRAINT fk_venda_func     FOREIGN KEY (id_funcionario)
        REFERENCES funcionarios(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------------------------------------
-- Tabela: itens_venda
-- Linhas de cada venda (produto + quantidade + subtotal).
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS itens_venda (
    id          INT           NOT NULL AUTO_INCREMENT,
    id_venda    INT           NOT NULL,
    id_produto  INT           NOT NULL,
    quantidade  INT           NOT NULL CHECK (quantidade > 0),
    subtotal    DECIMAL(10,2) NOT NULL,
    CONSTRAINT pk_itens_venda      PRIMARY KEY (id),
    CONSTRAINT fk_item_venda       FOREIGN KEY (id_venda)
        REFERENCES vendas(id)   ON DELETE CASCADE,
    CONSTRAINT fk_item_produto     FOREIGN KEY (id_produto)
        REFERENCES produtos(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
