-- Script de referência das tabelas criadas pela aplicação.
-- Observação: o Hibernate (hibernate.hbm2ddl.auto=update) cria essas tabelas
-- automaticamente na primeira execução. Este script serve como documentação
-- do modelo de dados (Etapa 1 - Passo 2 e 3) e também pode ser executado
-- manualmente caso deseje criar o banco antes de rodar a aplicação.

CREATE TABLE IF NOT EXISTS orcamento (
    id                        BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero_orcamento          VARCHAR(20)  NOT NULL UNIQUE,
    nome_usuario              VARCHAR(120) NOT NULL,
    data_criacao              TIMESTAMP    NOT NULL,
    area_construida_m2        DOUBLE       NOT NULL,
    perimetro_m               DOUBLE       NOT NULL,
    altura_parede_m           DOUBLE       NOT NULL,
    numero_pavimentos         INT          NOT NULL,
    numero_comodos            INT          NOT NULL,
    tipo_fundacao             VARCHAR(20)  NOT NULL,
    margem_lucro_percentual   DECIMAL(10,2) NOT NULL,
    custo_materiais           DECIMAL(12,2) NOT NULL,
    valor_final               DECIMAL(12,2) NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_numero_orcamento ON orcamento (numero_orcamento);
CREATE INDEX IF NOT EXISTS idx_nome_usuario ON orcamento (nome_usuario);

CREATE TABLE IF NOT EXISTS item_material (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome_material   VARCHAR(60)   NOT NULL,
    unidade_medida  VARCHAR(15)   NOT NULL,
    quantidade      DECIMAL(12,2) NOT NULL,
    valor_unitario  DECIMAL(12,2) NOT NULL,
    valor_total     DECIMAL(12,2) NOT NULL,
    orcamento_id    BIGINT        NOT NULL,
    CONSTRAINT fk_item_orcamento FOREIGN KEY (orcamento_id) REFERENCES orcamento (id)
);
