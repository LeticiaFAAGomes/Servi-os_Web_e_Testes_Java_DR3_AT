# 🏨 API de Gerenciamento de Reservas de Hotéis

Este projeto é uma **API RESTful** desenvolvida com **Spring Boot**, dividida em dois microsserviços:

- `HotelApi`: responsável pelo gerenciamento de reservas.
- `reserva-detalhe-api`: fornece os dados de cartão de crédito dos hóspedes via API externa.

O projeto foi desenvolvido para o **Teste de Performance 3** da disciplina de **Desenvolvimento de Serviços Web e Testes com Java**.

---

## 🔗 Integração entre microsserviços

A comunicação entre os serviços é feita via **Feign Client**. O `HotelApi` consome o endpoint `/cartao/{id}` exposto pelo `reserva-detalhe-api` para obter os dados do cartão de crédito de um hóspede e integrá-los à reserva.

---

## 🚀 Como configurar e executar o projeto

### Pré-requisitos

- Java 17+
- Maven

### Passos para execução

1. **Clone o repositório**

   ```bash
   git clone https://github.com/LeticiaFAAGomes/Servicos_Web_e_Testes_Java_DR3_AT.git
   cd HotelApi
   ```

2. **Configure os arquivos `application.properties`**: Defina as URLs e tokens necessários para o consumo da API externa.

3. **Execute os microsserviços separadamente**:

   ```bash
   mvn spring-boot:run
   ```

4. **Acesse a API**:
   ```
   http://localhost:8080/api/reservas
   ```

---

## 📍 Endpoints

### Listar Reservas

| Método     | Tipo | URL                                 |
| ---------- | ---- | ----------------------------------- |
| obterLista | GET  | http://localhost:8080/api/reservas/ |

### Cadastrar Nova Reserva

| Método  | Tipo | URL                                 |
| ------- | ---- | ----------------------------------- |
| incluir | POST | http://localhost:8080/api/reservas/ |

**Exemplo de JSON**:

```json
    {
        "titular": "Joana Barbosa",
        "numeroQuarto": 35,
        "tipoReserva": "INDIVIDUAL",
        "ehAtiva": true,
        "checkIn": "2025-10-01T14:00:00",
        "valorTotal": 450.0,
                "cartaoCredito": {
            "type": "Visa",
            "number": "2467890833141630",
            "expiration": "02/27"
        }
    }
```

### Obter Reserva Por ID

| Método     | Tipo | URL                                     |
| ---------- | ---- | --------------------------------------- |
| obterPorId | GET  | http://localhost:8080/api/reservas/{id} |

### Alterar Reserva

| Método  | Tipo | URL                                     |
| ------- | ---- | --------------------------------------- |
| alterar | PUT  | http://localhost:8080/api/reservas/{id} |

**Exemplo de JSON**:

```json
    {
        "id": 1,
        "titular": "Carlos Silva",
        "numeroQuarto": 35,
        "tipoReserva": "INDIVIDUAL",
        "ehAtiva": true,
        "checkIn": "2025-10-01T14:00:00",
        "valorTotal": 450.0,
        "cartaoCredito": {
            "type": "Discover Card",
            "number": "6467890833141630",
            "expiration": "08/28"
        }
    }
```

### Excluir Reserva

| Método  | Tipo   | URL                                     |
| ------- | ------ | --------------------------------------- |
| excluir | DELETE | http://localhost:8080/api/reservas/{id} |

---

## 🧪 Testes com Postman

- Crie uma coleção chamada `reservas-api`.
- Adicione os endpoints com os métodos e URLs correspondentes.
- Teste os métodos:
  - **GET**: `/api/reservas` e `/api/reservas/{id}`
  - **POST**: Envie o JSON de exemplo.
  - **PUT**: Atualize uma reserva existente.
  - **DELETE**: Remova uma reserva.

---

## 📦 Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Cloud OpenFeign
- Maven

---

## 👩‍💻 Autora

Letícia Gomes  
Projeto desenvolvido para a disciplina de Serviços Web e Testes – DR3.
