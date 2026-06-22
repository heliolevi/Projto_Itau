# 🚀 Desafio Itaú - API de Estatísticas de Transações

Esta é uma API REST desenvolvida em Spring Boot para receber transações e calcular estatísticas dos eventos que aconteceram nos últimos 60 segundos.

---

## 🛠️ Tecnologias Utilizadas

* **Java 21**
* **Spring Boot 4.1.0**
* **Maven** (Gerenciador de dependências)

---

## 🏃 Como Rodar o Projeto Localmente

### Pré-requisitos
* Ter o Java 17 ou superior instalado.
* Git instalado para clonar o repositório.

### Passo a Passo
1. Clone o repositório em sua máquina:
   ```bash
   git clone git@github.com:heliolevi/Projto_Itau.git
Entre na pasta correta do projeto:

Bash
cd Projto_Itau
Instale as dependências e compile o projeto usando o Maven Wrapper:

Bash
./mvnw clean install
Execute a aplicação através da sua IDE de preferência (como IntelliJ) rodando a classe principal ProjetoItauApplication.java.

A API estará disponível em: http://localhost:8080

📬 Endpoints e Como Testar
1. Criar Transação [POST]
Recebe um valor e a data/hora da transação.

URL: http://localhost:8080/transacao

Regras de validação: O valor não pode ser negativo e a data não pode ser no futuro (retorna 422).

Corpo da Requisição (JSON):

JSON
{
    "valor": 250.00,
    "dataHora": "2026-06-22T10:06:30.000-03:00"
}
Resposta de Sucesso: 201 Created

2. Buscar Estatísticas [GET]
Retorna a soma, média, valor máximo, mínimo e quantidade de transações feitas nos últimos 60 segundos.

URL: http://localhost:8080/estatistica

Resposta de Sucesso: 200 OK

JSON
{
    "count": 1,
    "sum": 250.00,
    "avg": 250.00,
    "min": 250.00,
    "max": 250.00
}
Developed by Hélio Vieira 😎
