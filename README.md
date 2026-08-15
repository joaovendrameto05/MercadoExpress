# Mercado Express API — CP4 Parte I

**Disciplina:** Tecnologia em Análise e Desenvolvimento de Sistemas (TDS)
**Professor:** Dr. Marcel Stefan Wagner

## Integrantes

* **João Victor Vendrameto** — RM 563665
* **Gabriel Ambrósio** — RM 556552

---

## Sobre o Projeto

O **Mercado Express API** é uma aplicação RESTful desenvolvida em **Java** com **Spring Boot**, criada para o gerenciamento de produtos e estoque de um estabelecimento do segmento Mercado Express.

A API permite realizar as principais operações de gerenciamento de produtos, contemplando o **CRUD completo**:

* Criação de produtos
* Consulta de produtos
* Atualização de produtos
* Exclusão de produtos

A aplicação utiliza **Oracle Database** para persistência dos dados e implementa o **Nível 3 de Maturidade de Richardson**, utilizando **HATEOAS** para disponibilizar links navegáveis nas respostas da API.

---

## Tecnologias Utilizadas

| Tecnologia         | Utilização                            |
| ------------------ | ------------------------------------- |
| Java 25            | Linguagem de programação              |
| Spring Boot        | Desenvolvimento da API REST           |
| Spring Web         | Criação dos endpoints HTTP            |
| Spring Data JPA    | Persistência e acesso aos dados       |
| Spring HATEOAS     | Implementação de HATEOAS              |
| Oracle Database    | Banco de dados                        |
| Oracle Driver      | Conexão com o banco Oracle            |
| Lombok             | Redução de código boilerplate         |
| Maven              | Gerenciamento de dependências e build |
| Visual Studio Code | Ambiente de desenvolvimento           |

---

## Arquitetura da Aplicação

A aplicação segue uma arquitetura baseada no padrão utilizado pelo **Spring Boot**, separando as responsabilidades entre as principais camadas:

```text
Cliente
   |
   v
Controller
   |
   v
Service
   |
   v
Repository
   |
   v
Oracle Database
```

### Camadas

**Controller**
Responsável por receber as requisições HTTP e disponibilizar os endpoints da API.

**Service**
Responsável pelas regras de negócio e pelo processamento das operações realizadas sobre os produtos.

**Repository**
Responsável pela comunicação com o banco de dados utilizando Spring Data JPA.

**Entity**
Representa a estrutura dos produtos persistidos no banco de dados.

---

## Configuração da Aplicação

Durante o desenvolvimento e os testes locais, a aplicação é executada na porta **8082**:

```text
http://localhost:8082
```

A entidade `Produto` está mapeada para a tabela `TDS_TB_MERCADO` no banco de dados Oracle.

### Estrutura da tabela

| Campo     | Descrição                                   |
| --------- | ------------------------------------------- |
| `id`      | Identificador único do produto              |
| `nome`    | Nome do produto                             |
| `tipo`    | Tipo ou categoria do produto                |
| `setor`   | Setor do mercado ao qual o produto pertence |
| `tamanho` | Tamanho ou quantidade do produto            |
| `preco`   | Preço do produto                            |

---

## Deploy

A API foi preparada para execução em ambiente de deploy.


# Endpoints da API

A API disponibiliza os endpoints necessários para realizar todas as operações do CRUD.

| Método   | Endpoint        | Descrição                      |
| -------- | --------------- | ------------------------------ |
| `GET`    | `/mercado`      | Lista todos os produtos        |
| `GET`    | `/mercado/{id}` | Consulta um produto específico |
| `POST`   | `/mercado`      | Cadastra um novo produto       |
| `PUT`    | `/mercado/{id}` | Atualiza um produto            |
| `DELETE` | `/mercado/{id}` | Remove um produto              |

---

## 1. CREATE — Cadastro de Produto

Cria um novo produto no banco de dados.

**Método:**

```http
POST /mercado
```

**Exemplo de requisição:**

```json
{
  "nome": "Sabão em Pó OMO",
  "tipo": "Limpeza",
  "setor": "Higiene e Casa",
  "tamanho": "2kg",
  "preco": 24.90
}
```

---

## 2. READ — Listagem de Produtos

Retorna todos os produtos cadastrados.

**Método:**

```http
GET /mercado
```

**Exemplo de resposta:**

```json
[
  {
    "id": 1,
    "nome": "Sabão em Pó OMO",
    "tipo": "Limpeza",
    "setor": "Higiene e Casa",
    "tamanho": "2kg",
    "preco": 24.90,
    "_links": {
      "self": {
        "href": "/mercado/1"
      }
    }
  }
]
```

A resposta utiliza HATEOAS para disponibilizar links relacionados ao recurso retornado.

---

## 3. READ — Consulta por ID

Consulta um produto específico utilizando seu identificador.

**Método:**

```http
GET /mercado/{id}
```

**Exemplo:**

```http
GET /mercado/1
```

**Exemplo de resposta:**

```json
{
  "id": 1,
  "nome": "Sabão em Pó OMO",
  "tipo": "Limpeza",
  "setor": "Higiene e Casa",
  "tamanho": "2kg",
  "preco": 24.90,
  "_links": {
    "self": {
      "href": "/mercado/1"
    },
    "mercado": {
      "href": "/mercado"
    }
  }
}
```

---

## 4. UPDATE — Atualização de Produto

Atualiza os dados de um produto existente.

**Método:**

```http
PUT /mercado/{id}
```

**Exemplo:**

```http
PUT /mercado/1
```

**Exemplo de requisição:**

```json
{
  "nome": "Sabão em Pó OMO Lavagem Perfeita",
  "tipo": "Limpeza",
  "setor": "Higiene e Casa",
  "tamanho": "2kg",
  "preco": 27.90
}
```

---

## 5. DELETE — Exclusão de Produto

Remove um produto do banco de dados.

**Método:**

```http
DELETE /mercado/{id}
```

**Exemplo:**

```http
DELETE /mercado/1
```

---

# Persistência de Dados

A aplicação utiliza **Oracle Database** para armazenar os produtos cadastrados.

A integração com o banco é realizada utilizando:

* Spring Data JPA
* Hibernate
* Oracle JDBC Driver

O mapeamento entre a aplicação e o banco de dados é realizado por meio das entidades JPA.

---

# HATEOAS

A API implementa o **Nível 3 de Maturidade de Richardson**, utilizando o padrão HATEOAS.

As respostas da API podem apresentar links relacionados aos recursos, permitindo que o cliente descubra ações e endpoints disponíveis a partir da própria resposta.

Exemplo:

```json
"_links": {
  "self": {
    "href": "/mercado/1"
  },
  "mercado": {
    "href": "/mercado"
  }
}
```

Essa abordagem facilita a navegação entre os recursos da API e reduz a necessidade de o cliente conhecer previamente todas as rotas disponíveis.

---

# Como Executar o Projeto

## Pré-requisitos

Antes de executar a aplicação, é necessário possuir:

* Java 25 ou superior
* Maven
* Oracle Database
* Visual Studio Code ou outra IDE compatível
* Git

## Clonar o Repositório

```bash
git clone URL_DO_REPOSITORIO
```

Acesse o diretório do projeto:

```bash
cd nome-do-projeto
```

## Configurar o Banco de Dados

Configure as credenciais de acesso ao Oracle Database no arquivo de configuração da aplicação.

Exemplo:

```properties
spring.datasource.url=URL_DO_BANCO
spring.datasource.username=USUARIO
spring.datasource.password=SENHA
```

As credenciais utilizadas no ambiente local não devem ser versionadas no GitHub.

## Executar a Aplicação

Utilizando Maven:

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

Após a inicialização, a API estará disponível em:

```text
http://localhost:8082
```

---

# Testes da API

Os endpoints podem ser testados utilizando ferramentas como:

* Postman
* Insomnia
* Thunder Client
* cURL

As operações de teste devem contemplar o CRUD completo:

```text
POST    /mercado
GET     /mercado
GET     /mercado/{id}
PUT     /mercado/{id}
DELETE  /mercado/{id}
```

---

# Estrutura do Projeto

```text
src
└── main
    ├── java
    │   └── ...
    └── resources
        └── application.properties
```

A estrutura interna pode variar de acordo com a organização das classes e pacotes utilizados no desenvolvimento.

---

# Objetivo

O projeto tem como objetivo aplicar conceitos de desenvolvimento de APIs RESTful utilizando Java e Spring Boot, trabalhando com persistência de dados, operações CRUD, integração com Oracle Database e implementação do nível mais avançado do modelo de maturidade REST de Richardson por meio do HATEOAS.

**Gabriel Ambrósio**
RM 556552
