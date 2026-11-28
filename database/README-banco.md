# 🗄️ Configuração do Banco de Dados — PokéVault (PostgreSQL)

Este documento explica como criar e configurar o banco de dados PostgreSQL para o projeto PokéVault.

---

## Pré-requisitos

- **PostgreSQL** instalado (versão 12 ou superior recomendada).
- O comando `psql` acessível no terminal.

> **Windows:** Se o comando `psql` não for reconhecido, adicione a pasta `bin` do PostgreSQL ao PATH do sistema.  
> Exemplo: `C:\Program Files\PostgreSQL\16\bin`  
> Ou abra o aplicativo **SQL Shell (psql)** que é instalado junto com o PostgreSQL.

---

## Passo a passo

### 1. Crie o banco de dados

Conecte-se ao PostgreSQL (`psql -U postgres`) e crie o banco:

```sql
CREATE DATABASE pokevault;
```

> **Não é necessário rodar scripts SQL manualmente.** O arquivo `src/main/resources/schema.sql` é idempotente (`IF NOT EXISTS`, `ON CONFLICT DO NOTHING`) e é executado automaticamente pelo Spring Boot ao iniciar a aplicação (`spring.sql.init.mode: always`).

As seguintes tabelas serão criadas e populadas automaticamente:
- `estado` (27 estados brasileiros)
- `cidade` (principais cidades)
- `usuario`
- `colecao`
- `carta`
- `minha_carta`

---

## Configuração das variáveis de ambiente

O arquivo `src/main/resources/application.yaml` lê a conexão via variáveis de ambiente:

```yaml
spring:
  datasource:
    url: ${DB_URL:jdbc:postgresql://localhost:5432/pokevault}
    username: ${DB_USER:postgres}
    password: ${DB_PASSWORD}
```

Defina obrigatoriamente `DB_PASSWORD` (e opcionalmente `DB_URL` e `DB_USER`) antes de executar:

**Windows (PowerShell):**
```powershell
$env:DB_PASSWORD = "sua_senha"
# Opcionais:
# $env:DB_URL = "jdbc:postgresql://localhost:5432/pokevault"
# $env:DB_USER = "postgres"
```

**Linux/Mac:**
```bash
export DB_PASSWORD=sua_senha
# Opcionais:
# export DB_URL=jdbc:postgresql://localhost:5432/pokevault
# export DB_USER=postgres
```

---

## Executar a aplicação

Após criar o banco `pokevault` e definir `DB_PASSWORD`:

```bash
./mvnw spring-boot:run
```

Ou no Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Acesse: [http://localhost:8080](http://localhost:8080)
