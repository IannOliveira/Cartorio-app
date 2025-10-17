CREATE TABLE situacoes_cartorio (
    id VARCHAR(20) PRIMARY KEY,
    nome VARCHAR(50) NOT NULL
);

INSERT INTO situacoes_cartorio (id, nome) VALUES
('SIT_ATIVO', 'Ativo'),
('SIT_BLOQUEADO', 'Bloqueado');