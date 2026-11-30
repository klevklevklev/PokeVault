-- ==========================================
-- PokéVault - Schema PostgreSQL
-- ==========================================
-- Executado automaticamente na inicialização do Spring Boot
-- (spring.sql.init.mode: always) ou manualmente via psql:
--   psql -U postgres -d pokevault -f src/main/resources/schema.sql
-- ==========================================

CREATE TABLE IF NOT EXISTS estado (
    id BIGSERIAL PRIMARY KEY,
    sigla VARCHAR(2) NOT NULL UNIQUE,
    nome VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS cidade (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    estado_sigla VARCHAR(2) NOT NULL,
    CONSTRAINT fk_cidade_estado FOREIGN KEY (estado_sigla) REFERENCES estado(sigla)
);

CREATE TABLE IF NOT EXISTS usuario (
    id BIGSERIAL PRIMARY KEY,
    nome_usuario VARCHAR(50) NOT NULL UNIQUE,
    senha VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    estado VARCHAR(2) NOT NULL,
    cidade VARCHAR(100) NOT NULL,
    data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS colecao (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(500),
    data_lancamento DATE,
    usuario_id BIGINT,
    CONSTRAINT fk_colecao_usuario FOREIGN KEY (usuario_id) REFERENCES usuario(id)
);

ALTER TABLE colecao ADD COLUMN IF NOT EXISTS usuario_id BIGINT;
ALTER TABLE colecao DROP CONSTRAINT IF EXISTS colecao_nome_key;

CREATE TABLE IF NOT EXISTS carta (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    raridade VARCHAR(50) NOT NULL,
    imagem_url VARCHAR(500),
    hp INT,
    colecao_id BIGINT NOT NULL,
    usuario_id BIGINT,
    CONSTRAINT fk_carta_colecao FOREIGN KEY (colecao_id) REFERENCES colecao(id),
    CONSTRAINT fk_carta_usuario FOREIGN KEY (usuario_id) REFERENCES usuario(id)
);

ALTER TABLE carta ADD COLUMN IF NOT EXISTS usuario_id BIGINT;

CREATE TABLE IF NOT EXISTS minha_carta (
    id BIGSERIAL PRIMARY KEY,
    usuario_id BIGINT NOT NULL,
    carta_id BIGINT NOT NULL,
    quantidade INT NOT NULL DEFAULT 1,
    estado VARCHAR(50) NOT NULL,
    data_aquisicao DATE,
    observacoes VARCHAR(500),
    CONSTRAINT fk_minha_carta_usuario FOREIGN KEY (usuario_id) REFERENCES usuario(id),
    CONSTRAINT fk_minha_carta_carta FOREIGN KEY (carta_id) REFERENCES carta(id)
);

-- ==========================================
-- CARGA INICIAL DE ESTADOS BRASILEIROS
-- ==========================================
INSERT INTO estado (sigla, nome) VALUES ('AC', 'Acre') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('AL', 'Alagoas') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('AP', 'Amapa') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('AM', 'Amazonas') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('BA', 'Bahia') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('CE', 'Ceara') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('DF', 'Distrito Federal') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('ES', 'Espirito Santo') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('GO', 'Goias') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('MA', 'Maranhao') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('MT', 'Mato Grosso') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('MS', 'Mato Grosso do Sul') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('MG', 'Minas Gerais') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('PA', 'Para') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('PB', 'Paraiba') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('PR', 'Parana') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('PE', 'Pernambuco') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('PI', 'Piaui') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('RJ', 'Rio de Janeiro') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('RN', 'Rio Grande do Norte') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('RS', 'Rio Grande do Sul') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('RO', 'Rondonia') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('RR', 'Roraima') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('SC', 'Santa Catarina') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('SP', 'Sao Paulo') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('SE', 'Sergipe') ON CONFLICT (sigla) DO NOTHING;
INSERT INTO estado (sigla, nome) VALUES ('TO', 'Tocantins') ON CONFLICT (sigla) DO NOTHING;

-- ==========================================
-- CARGA INICIAL DE CIDADES PRINCIPAIS
-- ==========================================
INSERT INTO cidade (nome, estado_sigla) SELECT 'Sao Paulo', 'SP' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Sao Paulo' AND estado_sigla='SP');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Campinas', 'SP' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Campinas' AND estado_sigla='SP');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Santos', 'SP' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Santos' AND estado_sigla='SP');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Ribeirao Preto', 'SP' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Ribeirao Preto' AND estado_sigla='SP');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Sao Jose dos Campos', 'SP' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Sao Jose dos Campos' AND estado_sigla='SP');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Sorocaba', 'SP' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Sorocaba' AND estado_sigla='SP');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Santo Andre', 'SP' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Santo Andre' AND estado_sigla='SP');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Osasco', 'SP' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Osasco' AND estado_sigla='SP');

INSERT INTO cidade (nome, estado_sigla) SELECT 'Rio de Janeiro', 'RJ' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Rio de Janeiro' AND estado_sigla='RJ');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Niteroi', 'RJ' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Niteroi' AND estado_sigla='RJ');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Petropolis', 'RJ' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Petropolis' AND estado_sigla='RJ');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Duque de Caxias', 'RJ' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Duque de Caxias' AND estado_sigla='RJ');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Cabo Frio', 'RJ' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Cabo Frio' AND estado_sigla='RJ');

INSERT INTO cidade (nome, estado_sigla) SELECT 'Belo Horizonte', 'MG' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Belo Horizonte' AND estado_sigla='MG');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Uberlandia', 'MG' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Uberlandia' AND estado_sigla='MG');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Contagem', 'MG' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Contagem' AND estado_sigla='MG');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Juiz de Fora', 'MG' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Juiz de Fora' AND estado_sigla='MG');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Ouro Preto', 'MG' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Ouro Preto' AND estado_sigla='MG');

INSERT INTO cidade (nome, estado_sigla) SELECT 'Curitiba', 'PR' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Curitiba' AND estado_sigla='PR');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Londrina', 'PR' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Londrina' AND estado_sigla='PR');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Maringa', 'PR' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Maringa' AND estado_sigla='PR');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Foz do Iguacu', 'PR' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Foz do Iguacu' AND estado_sigla='PR');

INSERT INTO cidade (nome, estado_sigla) SELECT 'Porto Alegre', 'RS' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Porto Alegre' AND estado_sigla='RS');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Caxias do Sul', 'RS' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Caxias do Sul' AND estado_sigla='RS');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Pelotas', 'RS' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Pelotas' AND estado_sigla='RS');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Gramado', 'RS' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Gramado' AND estado_sigla='RS');

INSERT INTO cidade (nome, estado_sigla) SELECT 'Florianopolis', 'SC' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Florianopolis' AND estado_sigla='SC');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Joinville', 'SC' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Joinville' AND estado_sigla='SC');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Blumenau', 'SC' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Blumenau' AND estado_sigla='SC');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Balneario Camboriu', 'SC' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Balneario Camboriu' AND estado_sigla='SC');

INSERT INTO cidade (nome, estado_sigla) SELECT 'Salvador', 'BA' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Salvador' AND estado_sigla='BA');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Feira de Santana', 'BA' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Feira de Santana' AND estado_sigla='BA');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Porto Seguro', 'BA' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Porto Seguro' AND estado_sigla='BA');

INSERT INTO cidade (nome, estado_sigla) SELECT 'Recife', 'PE' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Recife' AND estado_sigla='PE');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Olinda', 'PE' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Olinda' AND estado_sigla='PE');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Caruaru', 'PE' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Caruaru' AND estado_sigla='PE');

INSERT INTO cidade (nome, estado_sigla) SELECT 'Fortaleza', 'CE' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Fortaleza' AND estado_sigla='CE');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Juazeiro do Norte', 'CE' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Juazeiro do Norte' AND estado_sigla='CE');

INSERT INTO cidade (nome, estado_sigla) SELECT 'Brasilia', 'DF' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Brasilia' AND estado_sigla='DF');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Taguatinga', 'DF' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Taguatinga' AND estado_sigla='DF');

INSERT INTO cidade (nome, estado_sigla) SELECT 'Goiania', 'GO' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Goiania' AND estado_sigla='GO');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Anapolis', 'GO' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Anapolis' AND estado_sigla='GO');

INSERT INTO cidade (nome, estado_sigla) SELECT 'Vitoria', 'ES' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Vitoria' AND estado_sigla='ES');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Vila Velha', 'ES' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Vila Velha' AND estado_sigla='ES');

INSERT INTO cidade (nome, estado_sigla) SELECT 'Manaus', 'AM' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Manaus' AND estado_sigla='AM');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Belem', 'PA' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Belem' AND estado_sigla='PA');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Cuiaba', 'MT' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Cuiaba' AND estado_sigla='MT');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Campo Grande', 'MS' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Campo Grande' AND estado_sigla='MS');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Natal', 'RN' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Natal' AND estado_sigla='RN');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Joao Pessoa', 'PB' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Joao Pessoa' AND estado_sigla='PB');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Maceio', 'AL' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Maceio' AND estado_sigla='AL');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Aracaju', 'SE' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Aracaju' AND estado_sigla='SE');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Teresina', 'PI' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Teresina' AND estado_sigla='PI');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Sao Luis', 'MA' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Sao Luis' AND estado_sigla='MA');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Palmas', 'TO' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Palmas' AND estado_sigla='TO');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Porto Velho', 'RO' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Porto Velho' AND estado_sigla='RO');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Rio Branco', 'AC' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Rio Branco' AND estado_sigla='AC');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Macapa', 'AP' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Macapa' AND estado_sigla='AP');
INSERT INTO cidade (nome, estado_sigla) SELECT 'Boa Vista', 'RR' WHERE NOT EXISTS (SELECT 1 FROM cidade WHERE nome='Boa Vista' AND estado_sigla='RR');
