# PokeVault

Instrucoes de execucao do projeto.

## Requisitos

- Java JDK 21
- PostgreSQL

O projeto ja inclui o Maven Wrapper (`mvnw.cmd` para Windows e `mvnw` para Linux/macOS), nao sendo necessario instalar o Maven separadamente.

## 1. Preparar o banco de dados

Inicie o PostgreSQL na porta padrao `5432` e crie o banco de dados `pokevault`:

```sql
CREATE DATABASE pokevault;
```

Caso esteja usando o usuario `admin` com senha `admin`, garanta que ele exista e tenha permissao no banco `pokevault`.

## 2. Configurar as variaveis de ambiente

Antes de rodar a aplicacao, defina as variaveis de ambiente de conexao com o banco.

No PowerShell (Windows):

```powershell
$env:DATABASE_URL="jdbc:postgresql://localhost:5432/pokevault"
$env:DATABASE_USERNAME="admin"
$env:DATABASE_PASSWORD="admin"
```

No Prompt de Comando (CMD - Windows):

```cmd
set DATABASE_URL=jdbc:postgresql://localhost:5432/pokevault
set DATABASE_USERNAME=admin
set DATABASE_PASSWORD=admin
```

No Linux ou macOS:

```bash
export DATABASE_URL=jdbc:postgresql://localhost:5432/pokevault
export DATABASE_USERNAME=admin
export DATABASE_PASSWORD=admin
```

Substitua `admin` caso utilize outro usuario ou senha no PostgreSQL.

## 3. Executar a aplicacao

Entre na pasta `PokeVault` e execute o Maven Wrapper:

No Windows (PowerShell ou CMD):

```cmd
cd PokeVault
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
cd PokeVault
./mvnw spring-boot:run
```

Na inicializacao, o Spring Boot executa automaticamente o arquivo `src/main/resources/schema.sql`, criando as tabelas e inserindo os estados e cidades iniciais.

## 4. Acessar o sistema

Com a aplicacao em execucao, acesse no navegador:

http://localhost:8080

## 5. Executar os testes

Com o PostgreSQL em execucao e as variaveis de ambiente configuradas, execute:

```cmd
.\mvnw.cmd test
```
AGORA VAI