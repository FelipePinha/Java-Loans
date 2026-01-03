# Loans API

## Introdução
Este projeto é uma API REST desenvolvida para analisar a disponibilidade de diferentes tipos de empréstimos para clientes, baseando-se em critérios como renda, idade e localização.

O projeto é uma resolução para o desafio proposto no repositório [backend-br/desafios](https://github.com/backend-br/desafios/blob/master/loans/PROBLEM.md).

## Tecnologias Utilizadas
*   **Java 21**
*   **Spring Boot**
*   **Maven**

## Documentação da API

### Verificar Disponibilidade de Empréstimos

Este endpoint recebe os dados de um cliente e retorna os tipos de empréstimos disponíveis para ele, juntamente com as respectivas taxas de juros.

**URL:** `/customer-loans`
**Método:** `POST`

#### Corpo da Requisição (Request Body)

| Campo    | Tipo    | Descrição                            |
|----------|---------|--------------------------------------|
| age      | Integer | Idade do cliente                     |
| cpf      | String  | CPF do cliente                       |
| name     | String  | Nome do cliente                      |
| income   | Double  | Renda mensal do cliente              |
| location | String  | Localização do cliente (UF, ex: SP)  |

**Exemplo de Requisição:**

```json
{
  "age": 25,
  "cpf": "123.456.789-10",
  "name": "Erick Pinheiro",
  "income": 4000.0,
  "location": "SP"
}
```

#### Corpo da Resposta (Response Body)

| Campo         | Tipo   | Descrição                                              |
|---------------|--------|--------------------------------------------------------|
| customer      | String | Nome do cliente                                        |
| loans         | Array  | Lista de empréstimos disponíveis                       |
| loans.type    | String | Tipo do empréstimo (PERSONAL, GUARANTEED, CONSIGNMENT) |
| loans.interest_rate | Double | Taxa de juros do empréstimo                            |

**Exemplo de Resposta:**

```json
{
  "customer": "Erick Pinheiro",
  "loans": [
    {
      "type": "PERSONAL",
      "interest_rate": 4.0
    },
    {
      "type": "GUARANTEED",
      "interest_rate": 3.0
    }
  ]
}
```

## Regras de Negócio

A disponibilidade dos empréstimos segue as seguintes regras:

1.  **Empréstimo Pessoal (PERSONAL)**
    *   **Taxa de juros:** 4.0%
    *   **Disponibilidade:**
        *   Renda do cliente é igual ou inferior a R$ 3000.00.
        *   OU
        *   Renda do cliente está entre R$ 3000.00 e R$ 5000.00, o cliente tem menos de 30 anos e reside em "SP".

2.  **Empréstimo Consignado (CONSIGNMENT)**
    *   **Taxa de juros:** 2.0%
    *   **Disponibilidade:**
        *   Renda do cliente é igual ou superior a R$ 5000.00.

3.  **Empréstimo com Garantia (GUARANTEED)**
    *   **Taxa de juros:** 3.0%
    *   **Disponibilidade:**
        *   Segue as mesmas regras de disponibilidade do Empréstimo Pessoal.
