CREATE TABLE IF NOT EXISTS tb_contatos (
    id serial PRIMARY KEY,
    nome varchar(50) NOT NULL,
    email varchar(100),
    celular varchar(20)
);

CREATE TABLE IF NOT EXISTS tb_local (
    id serial PRIMARY KEY,
    nome varchar(50) NOT NULL,
    endereco varchar(150),
    nome_responsavel varchar(50),
    celular_responsavel varchar(20),
    email_responsavel varchar(100)
);

CREATE TABLE IF NOT EXISTS tb_compromissos (
    id serial PRIMARY KEY,
    id_contato integer NOT NULL REFERENCES tb_contatos(id),
    id_local integer NOT NULL REFERENCES tb_local(id),
    data varchar(20) NOT NULL,
    hora varchar(10) NOT NULL,
    observacao varchar(255)
);
