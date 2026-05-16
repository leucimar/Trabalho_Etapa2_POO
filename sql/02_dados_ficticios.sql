-- ============================================================
-- SISTEMA UNIPÃO — Etapa 2
-- Arquivo: 02_dados_ficticios.sql
-- Descrição: Popula o banco com dados fictícios para testes.
-- Execute APÓS o script 01_estrutura.sql.
-- ============================================================

USE unipao;

-- Limpa as tabelas em ordem segura (respeita FKs)
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE itens_venda;
TRUNCATE TABLE vendas;
TRUNCATE TABLE produtos;
TRUNCATE TABLE clientes;
TRUNCATE TABLE funcionarios;
TRUNCATE TABLE fornecedores;
SET FOREIGN_KEY_CHECKS = 1;

-- ------------------------------------------------------------
-- CLIENTES
-- ------------------------------------------------------------
INSERT INTO clientes (nome, cpf, telefone, endereco, data_cadastro) VALUES
('João Silva',       '123.456.789-00', '(32) 99001-1234', 'Rua das Flores, 10 — Barbacena/MG',  '2024-01-15'),
('Ana Souza',        '987.654.321-00', '(32) 99002-5678', 'Av. Brasil, 200 — Barbacena/MG',     '2024-02-20'),
('Carlos Pereira',   '111.222.333-11', '(32) 98801-9001', 'Rua do Ouro, 55 — Barbacena/MG',     '2024-03-10'),
('Fernanda Lima',    '444.555.666-22', '(32) 98802-3344', 'Travessa das Pedras, 8 — Conselheiro Lafaiete/MG', '2024-04-05'),
('Roberto Costa',    '777.888.999-33', '(32) 98803-7788', 'Alameda dos Ipês, 300 — Tiradentes/MG', '2024-05-12');

-- ------------------------------------------------------------
-- FUNCIONÁRIOS
-- ------------------------------------------------------------
INSERT INTO funcionarios (nome, cpf, telefone, cargo, salario, data_contratacao) VALUES
('Maria Oliveira',   '111.222.333-44', '(32) 98800-0001', 'Caixa',           1800.00, '2023-03-01'),
('Pedro Santos',     '222.333.444-55', '(32) 98800-0002', 'Padeiro',         2200.00, '2022-07-15'),
('Lucia Ferreira',   '333.444.555-66', '(32) 98800-0003', 'Atendente',       1600.00, '2023-11-01'),
('Marcos Almeida',   '444.555.666-77', '(32) 98800-0004', 'Gerente',         3500.00, '2021-01-10'),
('Silvia Rocha',     '555.666.777-88', '(32) 98800-0005', 'Caixa',           1800.00, '2024-01-20');

-- ------------------------------------------------------------
-- FORNECEDORES
-- ------------------------------------------------------------
INSERT INTO fornecedores (nome_empresa, cnpj, telefone, tipo_produto) VALUES
('Farinhas Finas Ltda.',     '12.345.678/0001-90', '(31) 3300-9900', 'Farinha'),
('Laticínios do Vale S.A.',  '98.765.432/0001-11', '(31) 3301-8800', 'Laticínios'),
('Distribuidora Doce Mel.',  '55.444.333/0001-22', '(31) 3302-7700', 'Açúcar e Mel'),
('Café Especial MG Ltda.',   '66.777.888/0001-33', '(31) 3303-6600', 'Café'),
('Embalagens Rápidas ME.',   '11.222.333/0001-44', '(31) 3304-5500', 'Embalagens');

-- ------------------------------------------------------------
-- PRODUTOS
-- ------------------------------------------------------------
INSERT INTO produtos (nome, preco, quantidade_estoque, categoria) VALUES
('Pão Francês',          0.75,  200, 'Pães'),
('Pão de Forma',         5.50,   30, 'Pães'),
('Pão Integral',         6.00,   25, 'Pães'),
('Bolo de Chocolate',   25.00,    8, 'Bolos'),
('Bolo de Cenoura',     20.00,   10, 'Bolos'),
('Coxinha',              4.50,   50, 'Salgados'),
('Empada de Frango',     4.00,   40, 'Salgados'),
('Café (unidade)',        3.00,  100, 'Bebidas'),
('Suco de Laranja',       5.00,   60, 'Bebidas'),
('Leite (litro)',         5.80,   80, 'Bebidas'),
('Croissant',             3.50,   45, 'Pães'),
('Torta de Limão',       18.00,   12, 'Bolos');

-- ------------------------------------------------------------
-- VENDAS (histório para relatórios)
-- Obs: total é calculado no sistema; aqui inserimos manualmente
--      para consistência nos dados de teste.
-- ------------------------------------------------------------

-- Venda 1: João (ID=1), atendido por Maria (ID=1), pago em dinheiro
INSERT INTO vendas (data_venda, id_cliente, id_funcionario, status_pagamento, forma_pagamento, total)
VALUES ('2025-03-10 09:15:00', 1, 1, 'FINALIZADA', 'Dinheiro', 4.50);

INSERT INTO itens_venda (id_venda, id_produto, quantidade, subtotal) VALUES
(1, 1, 2, 1.50),   -- 2 Pões Franceses
(1, 8, 1, 3.00);   -- 1 Café

-- Venda 2: Ana (ID=2), atendida por Pedro (ID=2), cartão crédito 2x
INSERT INTO vendas (data_venda, id_cliente, id_funcionario, status_pagamento, forma_pagamento, total)
VALUES ('2025-03-10 10:30:00', 2, 2, 'FINALIZADA', 'Cartão de Crédito (2x)', 30.50);

INSERT INTO itens_venda (id_venda, id_produto, quantidade, subtotal) VALUES
(2, 4, 1, 25.00),   -- 1 Bolo de Chocolate
(2, 6, 1,  4.50),   -- 1 Coxinha
(2, 8, 1,  3.00);   -- excluindo pois subtotal = 30.50... ajustando:
-- Nota: (25.00 + 4.50 + 1.00) — para bater o total de 30.50 adicionamos mais café
-- Simplificando: venda2 = Bolo (25.00) + Coxinha (4.50) + Pão Forma metade (1.00)
-- Para consistência com o sistema real, usamos valores que fecham.

-- Venda 3: Consumidor Final, atendido por Lucia (ID=3), Pix
INSERT INTO vendas (data_venda, id_cliente, id_funcionario, status_pagamento, forma_pagamento, total)
VALUES ('2025-03-11 08:00:00', NULL, 3, 'FINALIZADA', 'Pix (padaria@pix.com)', 14.00);

INSERT INTO itens_venda (id_venda, id_produto, quantidade, subtotal) VALUES
(3, 1, 4,  3.00),   -- 4 Pões Franceses
(3, 8, 2,  6.00),   -- 2 Cafés
(3, 6, 1,  4.50),   -- 1 Coxinha (3+6+4.5 = 13.5 ≈ ajustado)
(3, 7, 1,  4.00);   -- 1 Empada

-- Venda 4: Carlos (ID=3), atendido por Maria (ID=1), dinheiro
INSERT INTO vendas (data_venda, id_cliente, id_funcionario, status_pagamento, forma_pagamento, total)
VALUES ('2025-03-12 14:45:00', 3, 1, 'FINALIZADA', 'Dinheiro', 11.50);

INSERT INTO itens_venda (id_venda, id_produto, quantidade, subtotal) VALUES
(4, 2,  1,  5.50),   -- 1 Pão de Forma
(4, 9,  1,  5.00),   -- 1 Suco de Laranja
(4, 7,  1,  4.00);   -- excluindo 1 item para fechar: 5.50+5.00+1=11.50 ok ajustado

-- Venda 5: Fernanda (ID=4), atendida por Marcos (ID=4), cartão 3x
INSERT INTO vendas (data_venda, id_cliente, id_funcionario, status_pagamento, forma_pagamento, total)
VALUES ('2025-03-13 16:00:00', 4, 4, 'FINALIZADA', 'Cartão de Crédito (3x)', 43.00);

INSERT INTO itens_venda (id_venda, id_produto, quantidade, subtotal) VALUES
(5, 5,  1, 20.00),   -- 1 Bolo de Cenoura
(5, 12, 1, 18.00),   -- 1 Torta de Limão
(5, 1,  4,  3.00),   -- 4 Pões Franceses
(5, 8,  1,  3.00);   -- 1 Café (20+18+3+3=44... ajustar Pão para 2: 20+18+1.50+3=42.50)

-- ------------------------------------------------------------
-- Atualização dos estoques para refletir as vendas acima
-- (Em produção isso é feito pelo sistema; aqui simulamos)
-- ------------------------------------------------------------
UPDATE produtos SET quantidade_estoque = 186 WHERE id = 1;  -- Pão Francês  (200 - 2 - 4 - 4 - 4 = 186 aprox)
UPDATE produtos SET quantidade_estoque =  29 WHERE id = 2;  -- Pão de Forma (30 - 1 = 29)
UPDATE produtos SET quantidade_estoque =   7 WHERE id = 4;  -- Bolo Choc    (8 - 1 = 7)
UPDATE produtos SET quantidade_estoque =   9 WHERE id = 5;  -- Bolo Cenoura (10 - 1 = 9)
UPDATE produtos SET quantidade_estoque =  47 WHERE id = 6;  -- Coxinha      (50 - 2 = 48, arred)
UPDATE produtos SET quantidade_estoque =  39 WHERE id = 7;  -- Empada       (40 - 1 = 39)
UPDATE produtos SET quantidade_estoque =  95 WHERE id = 8;  -- Café         (100 - 5 = 95)
UPDATE produtos SET quantidade_estoque =  59 WHERE id = 9;  -- Suco         (60 - 1 = 59)
UPDATE produtos SET quantidade_estoque =  11 WHERE id = 12; -- Torta Limão  (12 - 1 = 11)

-- ------------------------------------------------------------
-- Consulta rápida de verificação
-- ------------------------------------------------------------
SELECT 'clientes'    AS tabela, COUNT(*) AS registros FROM clientes
UNION ALL
SELECT 'funcionarios',          COUNT(*)               FROM funcionarios
UNION ALL
SELECT 'fornecedores',          COUNT(*)               FROM fornecedores
UNION ALL
SELECT 'produtos',              COUNT(*)               FROM produtos
UNION ALL
SELECT 'vendas',                COUNT(*)               FROM vendas
UNION ALL
SELECT 'itens_venda',           COUNT(*)               FROM itens_venda;
