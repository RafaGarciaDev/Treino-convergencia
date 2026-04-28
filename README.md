# Treino API

API REST para registrar e acompanhar treinos de musculação. Feita com Java e Spring Boot.

## Sobre

Ideia surgiu da necessidade de controlar os exercícios da academia — séries, repetições e carga ao longo do tempo. Dá pra registrar cada exercício do treino, consultar por data e acompanhar a evolução.

Os dados ficam em memória (sem banco de dados), então reiniciando a aplicação os dados voltam ao estado inicial.

---

## Tecnologias

- Java 17
- Spring Boot 3.2.5
- Spring Web
- Spring Validation
- Gradle

---

## Pré-requisitos

- Java JDK 17 ou superior

```bash
java -version
```

---

## Como rodar

```bash
git clone https://github.com/seu-usuario/treino-api.git
cd treino-api
./gradlew bootRun
```

> Windows: `gradlew.bat bootRun`

A API sobe em `http://localhost:8080`

---

## Endpoints

| Método | Endpoint                     | O que faz                        |
|--------|------------------------------|----------------------------------|
| GET    | `/api/treinos`               | Lista todos os registros         |
| GET    | `/api/treinos/{id}`          | Busca um registro por ID         |
| GET    | `/api/treinos/data?data=`    | Filtra treinos por data          |
| POST   | `/api/treinos`               | Registra um novo exercício       |
| PUT    | `/api/treinos/{id}`          | Atualiza um registro             |
| DELETE | `/api/treinos/{id}`          | Remove um registro               |

---

## Exemplos

**Listar todos os treinos**
```bash
curl http://localhost:8080/api/treinos
```

**Buscar treinos de uma data específica**
```bash
curl "http://localhost:8080/api/treinos/data?data=2024-04-20"
```

**Registrar exercício**
```bash
curl -X POST http://localhost:8080/api/treinos \
  -H "Content-Type: application/json" \
  -d '{
    "exercicio": "Supino reto",
    "grupoMuscular": "peito",
    "series": 4,
    "repeticoes": 10,
    "cargaKg": 60.0,
    "data": "2024-04-27"
  }'
```

**Atualizar registro**
```bash
curl -X PUT http://localhost:8080/api/treinos/1 \
  -H "Content-Type: application/json" \
  -d '{
    "exercicio": "Supino reto",
    "grupoMuscular": "peito",
    "series": 4,
    "repeticoes": 12,
    "cargaKg": 65.0,
    "data": "2024-04-27",
    "observacao": "aumentei a carga essa semana"
  }'
```

**Deletar registro**
```bash
curl -X DELETE http://localhost:8080/api/treinos/1
```

---

## Campos do exercício

| Campo           | Tipo    | Obrigatório | Descrição                              |
|-----------------|---------|-------------|----------------------------------------|
| exercicio       | String  | Sim         | Nome do exercício                      |
| grupoMuscular   | String  | Não         | Ex: peito, costas, perna, ombro        |
| series          | Integer | Sim         | Número de séries                       |
| repeticoes      | Integer | Sim         | Número de repetições por série         |
| cargaKg         | Double  | Não         | Peso utilizado (null = peso corporal)  |
| data            | Date    | Não         | Data do treino (padrão: hoje)          |
| observacao      | String  | Não         | Anotação livre                         |

---

## Estrutura do projeto

```
src/main/java/com/treinoapi/
├── controller/    # recebe as requisições HTTP
├── service/       # regras de negócio
├── repository/    # acesso aos dados (mock em memória)
├── model/         # classe Treino
└── exception/     # tratamento de erros
```
