# Produtos API

Este repositório contém uma API para gerenciamento de produtos, desenvolvida em Java.

## Sobre

A **Produtos API** é uma aplicação backend destinada ao cadastro, atualização, consulta e remoção de produtos. É ideal para integrar com sistemas de e-commerce, ERP ou qualquer serviço que necessite gerenciar informações de produtos.

## Funcionalidades

- Cadastro de novos produtos
- Listagem de todos os produtos
- Consulta de produto por ID
- Atualização de informações de produto
- Remoção de produto

## Tecnologias Utilizadas

- **Java** (100%)
- [Spring Boot] (assumido, edite caso utilize outro framework)
- [JPA/Hibernate] (assumido para persistência)
- Banco de dados relacional (por exemplo, MySQL ou PostgreSQL)

## Como Executar

1. Clone o repositório:

   ```bash
   git clone https://github.com/laeciojn/produtos-api.git
   ```

2. Navegue até o diretório do projeto:

   ```bash
   cd produtos-api
   ```

3. Configure as variáveis de ambiente do banco de dados em `application.properties` (ou conforme instruções do projeto).

4. Compile e execute o projeto:

   ```bash
   ./mvnw spring-boot:run
   ```

5. Acesse a API via [http://localhost:8080](http://localhost:8080)

## Endpoints Exemplos

| Método | Endpoint           | Descrição            |
|--------|--------------------|----------------------|
| GET    | /produtos          | Listar produtos      |
| GET    | /produtos/{id}     | Detalhar produto     |
| POST   | /produtos          | Criar produto        |
| PUT    | /produtos/{id}     | Atualizar produto    |
| DELETE | /produtos/{id}     | Remover produto      |

## Contribuição

Contribuições são bem-vindas! Para contribuir, faça um fork, crie um branch para sua feature/correção e envie um pull request.

## Licença

Este projeto está sob a licença MIT.

---

Desenvolvido por [laeciojn](https://github.com/laeciojn)
