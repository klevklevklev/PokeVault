# 🎴 PokéVault

Sistema web acadêmico para gerenciamento de coleções de cartas Pokémon, desenvolvido com **Spring Boot**, **Spring Data JDBC**, **Thymeleaf** e **PostgreSQL**, com design estilizado em **Pixel Art**.

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem**: Java 21
- **Framework Web**: Spring Boot 3.4.2 (Spring Web MVC)
- **Acesso a Dados**: Spring Data JDBC (`ListCrudRepository`, métodos derivados e `@Query` pontuais — *sem JPA/Hibernate*)
- **Banco de Dados**: PostgreSQL (inicialização automática via `src/main/resources/schema.sql`)
- **Renderização Server-Side**: Thymeleaf (com templates e fragments reutilizáveis)
- **Testes**: JUnit 5 + Mockito (`spring-boot-starter-test`)
- **Front-end**: HTML5, CSS3 (Design System Pixel Art) e JavaScript puro

---

## 📋 Pré-requisitos

1. **Java JDK 21** instalado ([Adoptium / Temurin](https://adoptium.net/) ou Oracle JDK 21).
   - Verifique no terminal: `java -version` e `javac -version`
2. **PostgreSQL** instalado e em execução (porta padrão `5432`, usuário padrão `postgres`).
   - Verifique no terminal: `psql --version`

---

## 🚀 Como Executar

### Passo 1 — Criar o banco de dados no PostgreSQL

Conecte-se ao PostgreSQL (`psql -U postgres`) e crie o banco vazio:

```sql
CREATE DATABASE pokevault;
```

> As tabelas e a carga inicial de estados e cidades são criadas automaticamente ao subir a aplicação (`src/main/resources/schema.sql` com `spring.sql.init.mode: always`). Mais detalhes em [database/README-banco.md](database/README-banco.md).

---

### Passo 2 — Configurar as variáveis de ambiente

O arquivo `src/main/resources/application.yaml` lê a configuração do banco por variáveis de ambiente:

- `DB_PASSWORD` *(obrigatória, sem valor padrão)*
- `DB_URL` *(opcional, padrão: `jdbc:postgresql://localhost:5432/pokevault`)*
- `DB_USER` *(opcional, padrão: `postgres`)*

Defina no terminal antes de rodar:

- **Windows (PowerShell):**
  ```powershell
  $env:DB_PASSWORD = "sua_senha_do_postgres"
  ```
- **Windows (CMD):**
  ```cmd
  set DB_PASSWORD=sua_senha_do_postgres
  ```
- **Linux / macOS:**
  ```bash
  export DB_PASSWORD=sua_senha_do_postgres
  ```

---

### Passo 3 — Executar a aplicação

Na pasta raiz do projeto (`PokeVault/`):

- **Windows:**
  ```powershell
  .\mvnw.cmd spring-boot:run
  ```
- **Linux / macOS:**
  ```bash
  ./mvnw spring-boot:run
  ```

Quando aparecer `Started PokeVaultApplication in ... seconds`, acesse **[http://localhost:8080](http://localhost:8080)**.

---

## 🧪 Executar Testes

Os testes unitários de regra de negócio (JUnit 5 + Mockito) não dependem de banco de dados em execução. O teste `PokeVaultApplicationTests.contextLoads()` requer o PostgreSQL disponível.

```powershell
.\mvnw.cmd test
```

---

## 📦 Principais Módulos do Sistema

- **🔐 Autenticação (Login & Cadastro):** Validação de senha forte, CPF numérico com máscara e seleção dinâmica de Estado (UF) e Cidade via banco de dados. Sessão enxuta (`UsuarioSessao` com `id` e `nomeUsuario`) protegida por `HandlerInterceptor`.
- **📦 Coleções & Catálogo de Cartas:** CRUD completo com exibição em painéis horizontais, visualização ampliada da carta, filtros no banco por tipo/raridade/coleção e bloqueio de datas futuras.
- **⭐ Minha Coleção Pessoal:** Controle de exemplares físicos, quantidade, estado de conservação, data de aquisição (mínimo 1996) e validação de propriedade do registro.
- **⚙️ Configurações da Conta:** Alteração segura de senha.

---

## ⚠️ Limitação Conhecida de Segurança

- **Senhas em texto puro:** Atualmente as senhas são armazenadas e comparadas em texto puro no banco de dados porque o projeto não inclui `spring-security-crypto` no `pom.xml`. Em ambiente de produção, deve-se adicionar `spring-security-crypto` e utilizar `BCryptPasswordEncoder`.
