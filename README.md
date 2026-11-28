# PokéVault

## Sobre o projeto

PokéVault é uma aplicação web para gerenciamento de coleções de cartas Pokémon. O sistema permite cadastrar usuários, consultar e administrar cartas e coleções, além de registrar e organizar as cartas pertencentes à coleção pessoal de cada usuário.

## Funcionalidades

- Cadastro e autenticação de usuários.
- Gerenciamento de coleções.
- Cadastro, edição, exclusão e consulta de cartas.
- Filtros de cartas por tipo, raridade e coleção.
- Gerenciamento da coleção pessoal, incluindo quantidade, estado, data de aquisição e observações.
- Dashboard com informações sobre coleções e cartas do usuário.
- Alteração de senha e gerenciamento de dados da conta.

## Tecnologias utilizadas

- Java 21
- Spring Boot 3.4.2
- Spring MVC
- Thymeleaf
- Spring Data JDBC
- PostgreSQL
- Maven
- HTML, CSS e JavaScript

## Requisitos para executar

Antes de iniciar, instale:

- Java JDK 21.
- PostgreSQL.
- Git, caso deseje clonar o repositório.

O projeto inclui o Maven Wrapper, portanto não é necessário instalar o Maven separadamente.

## Configuração do banco de dados

### 1. Criar o banco

No PostgreSQL, crie um banco de dados chamado `pokevault`. Por exemplo, usando o SQL:

```sql
CREATE DATABASE pokevault;
```

O projeto utiliza PostgreSQL e espera que o banco esteja acessível localmente na porta padrão `5432`. Caso sua instalação utilize outra porta ou endereço, ajuste a URL de conexão nas variáveis de ambiente.

### 2. Configurar as variáveis de ambiente

O projeto utiliza variáveis de ambiente para definir os dados de conexão com o banco.

No Prompt de Comando do Windows, configure-as antes de executar a aplicação:

```cmd
set DATABASE_URL=jdbc:postgresql://localhost:5432/pokevault
set DATABASE_USERNAME=postgres
set DATABASE_PASSWORD=sua_senha
```

Substitua `postgres` pelo usuário do seu banco, se necessário, e `sua_senha` pela senha correspondente.

Essas configurações permanecem no terminal atual. Se abrir outro Prompt de Comando, será necessário configurá-las novamente, a menos que sejam definidas permanentemente no Windows.

## Como executar o projeto

### 1. Clonar o repositório

```bash
git clone https://github.com/klevklevklev/PokeVault.git
```

### 2. Entrar na pasta do projeto

```cmd
cd PokeVault
```

### 3. Configurar as variáveis de ambiente

No Prompt de Comando do Windows, execute:

```cmd
set DATABASE_URL=jdbc:postgresql://localhost:5432/pokevault
set DATABASE_USERNAME=postgres
set DATABASE_PASSWORD=sua_senha
```

### 4. Executar a aplicação

No Prompt de Comando do Windows:

```cmd
mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

O Spring Boot inicializará a aplicação e executará o script `schema.sql`, responsável pela criação das tabelas e pela carga inicial de estados e cidades, conforme a configuração de inicialização do projeto.

### 5. Acessar o sistema

Após a aplicação iniciar, acesse pelo navegador:

http://localhost:8080

## Estrutura do projeto

- `src/main/java`: código Java da aplicação.
- `controller`: controladores responsáveis pelas rotas e requisições.
- `model`: classes que representam as entidades do sistema.
- `repository`: acesso e operações com o banco de dados.
- `service`: regras de negócio.
- `config`: configurações e componentes de suporte.
- `src/main/resources/templates`: páginas HTML renderizadas pelo Thymeleaf.
- `src/main/resources/static`: arquivos CSS, JavaScript e imagens.
- `src/main/resources/schema.sql`: script de criação e inicialização do banco de dados.
- `src/main/resources/application.yaml`: configurações da aplicação e conexão com o banco.

