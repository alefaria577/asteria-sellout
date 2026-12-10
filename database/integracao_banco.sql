-- =====================================================================
-- SCRIPT DE CRIAÇÃO DO BANCO DE DADOS (ORACLE)
-- PROJETO: ASTÉRIA SELL-OUT
-- Para executar: Abra no Oracle SQL Developer e aperte F5 ou na Seta para executar tudo de uma vez
-- =====================================================================

-- --- SEÇÃO 1: CRIAÇÃO DAS TABELAS ---
-- ---------------------------------------------------------------------

CREATE TABLE INDUSTRIA (
    id_industria NUMBER(19) NOT NULL,
    nome VARCHAR2(255),
    cnpj VARCHAR2(18),
    data_criacao TIMESTAMP DEFAULT SYSTIMESTAMP,
    CONSTRAINT pk_industria PRIMARY KEY (id_industria)
);

CREATE TABLE VAREJISTA (
    id_varejista NUMBER(19) NOT NULL,
    nome_fantasia VARCHAR2(255),
    razao_social VARCHAR2(255),
    cnpj VARCHAR2(18),
    data_criacao TIMESTAMP DEFAULT SYSTIMESTAMP,
    CONSTRAINT pk_varejista PRIMARY KEY (id_varejista)
);

CREATE TABLE USUARIO (
    id_usuario NUMBER(19) NOT NULL,
    email VARCHAR2(255) UNIQUE,
    hash_senha VARCHAR2(255),
    tipo_usuario VARCHAR2(50), 
    id_industria_fk NUMBER(19),
    id_varejista_fk NUMBER(19),
    CONSTRAINT pk_usuario PRIMARY KEY (id_usuario),
    CONSTRAINT fk_usuario_industria FOREIGN KEY (id_industria_fk) REFERENCES INDUSTRIA(id_industria),
    CONSTRAINT fk_usuario_varejista FOREIGN KEY (id_varejista_fk) REFERENCES VAREJISTA(id_varejista)
);

CREATE TABLE PRODUTO (
    id_produto NUMBER(19) NOT NULL,
    id_industria_fk NUMBER(19) NOT NULL,
    nome_produto VARCHAR2(255),
    sku VARCHAR2(100),
    categoria VARCHAR2(100),
    CONSTRAINT pk_produto PRIMARY KEY (id_produto),
    CONSTRAINT fk_produto_industria FOREIGN KEY (id_industria_fk) REFERENCES INDUSTRIA(id_industria)
);

CREATE TABLE DADO_SELLOUT (
    id_sellout NUMBER(19) NOT NULL,
    id_varejista_fk NUMBER(19) NOT NULL,
    id_produto_fk NUMBER(19) NOT NULL,
    quantidade_vendida NUMBER(10),
    valor_total_venda NUMBER(10, 2), 
    data_venda DATE,
    metodo_coleta VARCHAR2(50),
    data_registro TIMESTAMP DEFAULT SYSTIMESTAMP,
    CONSTRAINT pk_dado_sellout PRIMARY KEY (id_sellout),
    CONSTRAINT fk_sellout_varejista FOREIGN KEY (id_varejista_fk) REFERENCES VAREJISTA(id_varejista),
    CONSTRAINT fk_sellout_produto FOREIGN KEY (id_produto_fk) REFERENCES PRODUTO(id_produto)
);

-- --- SEÇÃO 2: CRIAÇÃO DAS SEQUENCES ---
-- ---------------------------------------------------------------------

CREATE SEQUENCE SEQ_INDUSTRIA
START WITH 1
INCREMENT BY 1
NOCACHE;

CREATE SEQUENCE SEQ_VAREJISTA
START WITH 1
INCREMENT BY 1
NOCACHE;

CREATE SEQUENCE SEQ_USUARIO
START WITH 1
INCREMENT BY 1
NOCACHE;

CREATE SEQUENCE SEQ_PRODUTO
START WITH 1
INCREMENT BY 1
NOCACHE;

CREATE SEQUENCE SEQ_DADO_SELLOUT
START WITH 1
INCREMENT BY 1
NOCACHE;

-- --- SEÇÃO 3: DADOS INICIAIS (ESSENCIAL PARA TESTAR) ---
-- ---------------------------------------------------------------------

-- 1. Cria a Indústria (terá o ID 1)
INSERT INTO INDUSTRIA (id_industria, nome) 
VALUES (SEQ_INDUSTRIA.NEXTVAL, 'Indústria de Teste');

-- 2. Cria o Varejista (terá o ID 1)
-- (O front-end React usa o ID 1 como padrão no formulário)
INSERT INTO VAREJISTA (id_varejista, nome_fantasia) 
VALUES (SEQ_VAREJISTA.NEXTVAL, 'Mercadinho Teste (ID 1)');

-- 3. Cria o Produto (terá o ID 1 e será ligado à Indústria 1)
INSERT INTO PRODUTO (id_produto, id_industria_fk, nome_produto, sku, categoria) 
VALUES (
    SEQ_PRODUTO.NEXTVAL, 
    (SELECT MAX(id_industria) FROM INDUSTRIA), -- Pega o ID da indústria criada acima
    'Produto de Teste (Sabão)', 
    'SKU-TESTE-001', 
    'Limpeza'
);

-- 4. Salva todas as inserções
COMMIT;

-- --- FIM DO SCRIPT ---
SELECT 'Script de criação concluído com sucesso!' AS status FROM dual;