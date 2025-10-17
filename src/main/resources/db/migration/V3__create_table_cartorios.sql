CREATE TABLE cartorios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    observacao VARCHAR(250),
    situacao_id VARCHAR(20) NOT NULL,
    CONSTRAINT fk_cartorio_situacao FOREIGN KEY (situacao_id)
        REFERENCES situacoes_cartorio(id)
);

CREATE TABLE cartorio_atribuicao (
    cartorio_id INT NOT NULL,
    atribuicao_id VARCHAR(20) NOT NULL,
    PRIMARY KEY (cartorio_id, atribuicao_id),
    CONSTRAINT fk_cartorio FOREIGN KEY (cartorio_id)
        REFERENCES cartorios(id) ON DELETE CASCADE,
    CONSTRAINT fk_atribuicao FOREIGN KEY (atribuicao_id)
        REFERENCES atribuicoes_cartorio(id)
);