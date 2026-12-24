# Controle de Gastos — API REST

API REST para controle de gastos pessoais com cadastro de categorias, registro de receitas e despesas, filtros com paginação e relatórios mensais.

## Tecnologias
- Java 25 · Spring Boot 4.2.0 · Maven
- Spring WebMVC · Spring Data JPA · Bean Validation
- MySQL (Docker Compose) · H2 (testes)
- JUnit 5 · Mockito · MockMvc (`@WebMvcTest`)

## Como rodar localmente

1. Crie um arquivo `.env` na raiz do projeto (não versionado):
   ```env
   MYSQL_ROOT_PASSWORD=sua_senha_root
   DB_PORT=3306
   DB_PASSWORD=sua_senha_app
   ```
2. Suba o banco MySQL com Docker:
   ```bash
   docker compose up -d
   ```
3. Carregue as variáveis do `.env` e inicie a API:
   ```bash
   set -a && source .env && set +a
   ./mvnw spring-boot:run
   ```

## Testes automatizados
```bash
./mvnw test -Dtest="*ServiceTest,*ControllerTest"
```

## Principais Endpoints
| Método | Rota | Descrição |
|---|---|---|
| `GET` / `POST` | `/categorias` | Lista ou cria categoria |
| `GET` / `PUT` / `DELETE` | `/categorias/{id}` | Busca, atualiza ou remove categoria |
| `GET` / `POST` | `/transacoes` | Lista (com filtros `inicio`, `fim`, `tipo` e paginação) ou cria transação |
| `GET` / `PUT` / `DELETE` | `/transacoes/{id}` | Busca, atualiza ou remove transação |
| `GET` | `/relatorios/saldo?mes=YYYY-MM` | Receitas, despesas e saldo do mês |
| `GET` | `/relatorios/por-categoria?mes=YYYY-MM` | Total de despesas agrupado por categoria |
