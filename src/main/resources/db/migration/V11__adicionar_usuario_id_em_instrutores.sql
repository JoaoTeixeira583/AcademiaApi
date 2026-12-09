ALTER TABLE instrutores
    ADD COLUMN usuario_id BIGINT;

ALTER TABLE instrutores
    ADD CONSTRAINT fk_instrutores_usuario
        FOREIGN KEY (usuario_id) REFERENCES usuarios(id);

ALTER TABLE instrutores
    ADD CONSTRAINT uk_instrutores_usuario
        UNIQUE (usuario_id);