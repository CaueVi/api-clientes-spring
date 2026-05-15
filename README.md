# 🛒 API de Clientes

API REST desenvolvida com Spring Boot para gerenciar o cadastro de clientes de uma loja.

Projeto desenvolvido como atividade prática da disciplina de Programação Orientada a Objetos.

## 🚀 Tecnologias
- Java 21
- Spring Boot 3
- Maven

## 📁 Estrutura do Projeto
src/main/java/com/loja/clientes/

├── model/
│   └── Cliente.java
├── service/
│   └── ClienteService.java
├── controller/
│   └── ClienteController.java
└── ClientesApplication.java
## ▶️ Como executar
1. Clone o repositório
2. Abra o projeto no IntelliJ IDEA
3. Execute a classe `ClientesApplication.java`
4. A API estará disponível em `http://localhost:8080`

## 📌 Endpoints

| Método | URL | Descrição |
|--------|-----|-----------|
| GET | /clientes | Lista todos os clientes |
| GET | /clientes/{id} | Busca um cliente pelo ID |
| POST | /clientes | Cria um novo cliente |
| PUT | /clientes/{id} | Atualiza um cliente existente |
| DELETE | /clientes/{id} | Remove um cliente |

## 📨 Exemplo de JSON

```json
{
    "nome": "João Silva",
    "email": "joao@email.com",
    "idade": 30
}
```
