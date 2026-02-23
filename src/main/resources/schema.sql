CREATE TABLE IF NOT EXISTS professor (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    registro VARCHAR(30) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS aluno (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    ra VARCHAR(30) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS disciplina (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    carga_horaria INT NOT NULL,
    limite_vagas INT NOT NULL,
    professor_id BIGINT NOT NULL,
    CONSTRAINT fk_disciplina_professor FOREIGN KEY (professor_id) REFERENCES professor(id)
);

CREATE TABLE IF NOT EXISTS matricula (
    id BIGSERIAL PRIMARY KEY,
    aluno_id BIGINT NOT NULL,
    disciplina_id BIGINT NOT NULL,
    data_matricula TIMESTAMP NOT NULL,
    status VARCHAR(20) NOT NULL,
    CONSTRAINT fk_matricula_aluno FOREIGN KEY (aluno_id) REFERENCES aluno(id),
    CONSTRAINT fk_matricula_disciplina FOREIGN KEY (disciplina_id) REFERENCES disciplina(id)
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_matricula_ativa
    ON matricula (aluno_id, disciplina_id, status);
