```sql
-- ============================================================
-- EMANUEL CONECTA
-- Database Schema
-- PostgreSQL 18
-- ============================================================

-- ============================================================
-- 1. USUARIO
-- ============================================================

CREATE TABLE usuario (
    id_usuario BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    telefone VARCHAR(20),
    data_nascimento DATE,
    perfil VARCHAR(20) NOT NULL,
    status_cadastro VARCHAR(20) NOT NULL DEFAULT 'PENDENTE',
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    data_cadastro TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_usuario_perfil
        CHECK (
            perfil IN (
                'VISITANTE',
                'MEMBRO',
                'DIACONO',
                'PASTOR',
                'ADMINISTRADOR'
            )
        ),

    CONSTRAINT chk_usuario_status
        CHECK (
            status_cadastro IN (
                'PENDENTE',
                'APROVADO',
                'REJEITADO'
            )
        )
);


-- ============================================================
-- 2. AVISO
-- ============================================================

CREATE TABLE aviso (
    id_aviso BIGSERIAL PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    mensagem TEXT NOT NULL,
    data_publicacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    id_usuario BIGINT NOT NULL,

    CONSTRAINT fk_aviso_usuario
        FOREIGN KEY (id_usuario)
        REFERENCES usuario(id_usuario)
);


-- ============================================================
-- 3. PEDIDO DE ORAÇÃO
-- ============================================================

CREATE TABLE pedido_oracao (
    id_pedido BIGSERIAL PRIMARY KEY,
    id_usuario BIGINT NOT NULL,
    descricao TEXT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDENTE',
    data_pedido TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_pedido_oracao_usuario
        FOREIGN KEY (id_usuario)
        REFERENCES usuario(id_usuario),

    CONSTRAINT chk_pedido_oracao_status
        CHECK (
            status IN (
                'PENDENTE',
                'EM_ORACAO',
                'CONCLUIDO'
            )
        )
);


-- ============================================================
-- 4. EVENTO
-- ============================================================

CREATE TABLE evento (
    id_evento BIGSERIAL PRIMARY KEY,
    id_usuario BIGINT NOT NULL,
    titulo VARCHAR(150) NOT NULL,
    descricao TEXT,
    data_evento DATE NOT NULL,
    hora_evento TIME,
    local VARCHAR(150),
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    data_criacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_evento_usuario
        FOREIGN KEY (id_usuario)
        REFERENCES usuario(id_usuario)
);


-- ============================================================
-- 5. GRUPO DE JOVENS
-- ============================================================

CREATE TABLE grupo_jovens (
    id_grupo BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    descricao TEXT,
    link_whatsapp VARCHAR(500) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);


-- ============================================================
-- ÍNDICES
-- ============================================================

CREATE INDEX idx_aviso_usuario
    ON aviso(id_usuario);

CREATE INDEX idx_evento_usuario
    ON evento(id_usuario);

CREATE INDEX idx_pedido_oracao_usuario
    ON pedido_oracao(id_usuario);

CREATE INDEX idx_usuario_data_nascimento
    ON usuario(data_nascimento);


-- ============================================================
-- FIM DO SCRIPT
-- ============================================================

feat: adiciona schema do banco de dados
```
