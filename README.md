# SRV Comentários da Bíblia

API REST para consulta de comentários bíblicos por livro, capítulo e autor. O projeto normaliza nomes e abreviações dos livros bíblicos, consulta comentários armazenados no PostgreSQL e permite filtrar os resultados por **Shedd** ou **Spurgeon**.

## Funcionalidades

- Consulta de comentários por livro e capítulo.
- Filtro opcional por autor: `Shedd` ou `Spurgeon`.
- Aceitação de nomes completos, números de livros e abreviações (por exemplo: `Gênesis`, `Gn`, `genesis`, `10`).
- Identificação automática da versão/código do livro bíblico.
- Migrações e carga inicial dos dados com Flyway.
- Respostas padronizadas de erro e documentação OpenAPI.

## Tecnologias utilizadas

- Java 25
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JPA / Hibernate
- PostgreSQL
- Flyway
- SpringDoc OpenAPI / Swagger UI 3.2.1
- Spring Boot Actuator
- Bean Validation
- Lombok
- Maven
- Docker
- JUnit 5 e MockMvc


## Estrutura principal

```text
src/
├── main/java/com/valdirsantos714/biblia/comentarios/
│   ├── controller/       # Endpoints REST
│   ├── service/          # Regras de negócio
│   ├── repository/       # Consultas JPA
│   ├── entity/           # Entidades Commentary e Info
│   ├── mapper/           # Mapeamento e normalização dos livros
│   ├── enums/            # Enum com os autores disponíveis
│   └── exception/        # Erros e tratamento global
└── main/resources/
    ├── application.yaml
    └── db/migration/     # Migrações Flyway e dados iniciais
```

## Endpoints

### Consultar comentários

```http
GET /srv-comentarios-biblia/api/commentaries?book={livro}&chapter={capitulo}&author={autor}
```

Parâmetros:

| Parâmetro | Obrigatório | Descrição |
|---|---:|---|
| `book` | Sim | Nome, abreviação ou número/código do livro bíblico. |
| `chapter` | Sim | Número inteiro do capítulo, maior que zero. |
| `author` | Não | `Shedd` ou `Spurgeon`. Quando omitido, retorna todos os autores disponíveis. |

Exemplos:

```bash
curl "http://localhost:8081/srv-comentarios-biblia/api/commentaries?book=Gênesis&chapter=1"
curl "http://localhost:8081/srv-comentarios-biblia/api/commentaries?book=Gn&chapter=1&author=Shedd"
curl "http://localhost:8081/srv-comentarios-biblia/api/commentaries?book=Mateus&chapter=5&author=Spurgeon"
```

Exemplo de resposta:

```json
[
  {
    "id": 1,
    "bookNumber": 10,
    "chapterNumberFrom": 1,
    "verseNumberFrom": 1,
    "chapterNumberTo": 1,
    "verseNumberTo": 1,
    "isPreceding": null,
    "marker": null,
    "info": {
      "id": 1,
      "author": "Shedd",
      "description": "Comentário da Biblia SHEDD",
      "language": "pt",
      "detailedInfo": "Conversão do Módulo feito por Valdir"
    },
    "text": "Texto do comentário"
  }
]
```

### Documentação da API

- Swagger UI: `http://localhost:8081/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8081/v3/api-docs`

### Monitoramento

- Health: `http://localhost:8081/actuator/health`
- Informações do Actuator: `http://localhost:8081/actuator`

## Respostas de erro

Os erros são retornados em JSON padronizado:

```json
{
  "timestamp": "2026-12-09T14:29:00Z",
  "status": 404,
  "code": "SRV_COMENTARIOS_002",
  "message": "Livro não encontrado",
  "path": "/srv-comentarios-biblia/api/commentaries"
}
```

Exemplos de códigos de erro:

| Código | Status | Mensagem |
|---|---:|---|
| `SRV_COMENTARIOS_001` | 400 | Livro é obrigatório |
| `SRV_COMENTARIOS_002` | 404 | Livro não encontrado |
| `SRV_COMENTARIOS_003` | 400 | Capítulo é obrigatório |
| `SRV_COMENTARIOS_004` | 400 | Capítulo inválido |
| `SRV_COMENTARIOS_005` | 404 | Autor não disponível |
| `SRV_COMENTARIOS_006` | 500 | Erro interno do servidor |

## Banco de dados

O projeto usa PostgreSQL e cria duas tabelas principais:

- `infos`: metadados dos autores, idioma e descrição da obra.
- `commentaries`: livro, intervalo de capítulos/versículos, marcador e texto do comentário.

As migrações estão em `src/main/resources/db/migration/` e são executadas pelo Flyway na inicialização da aplicação.

## Configuração

Crie um banco PostgreSQL chamado `comentarios`:

```sql
CREATE DATABASE comentarios;
```

As configurações podem ser informadas pelas variáveis de ambiente:

| Variável | Padrão                                                                        |
|---|-------------------------------------------------------------------------------|
| `DB_URL` | `jdbc:postgresql://localhost:5432/comentarios`                                |
| `DB_USERNAME` | `postgres`                                                                    |
| `DB_PASSWORD` | vazio                                                                         |
| `APP_NAME` | `SRV-COMENTARIOS-BIBLIA`                                                                        |
| `OPENAPI_TITLE` | `SRV Comentários da Bíblia`                                                   |
| `OPENAPI_DESCRIPTION` | `API REST para consulta de comentários bíblicos por livro, capítulo e autor.` |
| `OPENAPI_VERSION` | `1.1.0`                                                                       |

Exemplo no Windows PowerShell:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/comentarios"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="sua_senha"
```

## Executando localmente

Pré-requisitos:

- JDK 25
- PostgreSQL
- Maven 

No Windows:

```powershell
mvn spring-boot:run
```

No Linux/macOS:

```bash
mvn spring-boot:run
```

A aplicação iniciará na porta `8081` por padrão.

## Executando com Docker

Compile a imagem:

```bash
docker build -t comentarios-api .
```

Execute a aplicação conectada ao PostgreSQL:

```bash
docker run --rm -p 8081:8081 \
  -e DB_URL="jdbc:postgresql://host.docker.internal:5432/comentarios" \
  -e DB_USERNAME="postgres" \
  -e DB_PASSWORD="sua_senha" \
  comentarios-api
```

