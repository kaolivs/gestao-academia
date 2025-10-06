# Greenway Fit API

API REST de gestão de academia com Spring Boot 3.5.5 e Java 17.

## Requisitos
- Java 17
- Maven 3.9+

## Executar
```bash
mvn spring-boot:run
```
A aplicação inicia em `http://localhost:8080`.

H2 Console: `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:file:./data/greenwayfit`  
User: `sa`  
Password: (vazio)

Swagger UI: `http://localhost:8080/swagger-ui.html`

## Endpoints (v1)
- `POST /api/v1/plans`
- `GET /api/v1/plans`
- `GET /api/v1/plans/{id}`
- `PUT /api/v1/plans/{id}`
- `DELETE /api/v1/plans/{id}`

- `POST /api/v1/trainings`
- `GET /api/v1/trainings`
- `GET /api/v1/trainings/{id}`
- `PUT /api/v1/trainings/{id}`
- `DELETE /api/v1/trainings/{id}`

- `POST /api/v1/students`
- `GET /api/v1/students`
- `GET /api/v1/students/{id}`
- `PUT /api/v1/students/{id}`
- `PATCH /api/v1/students/{id}/inactivate`

- `POST /api/v1/payments`
- `GET /api/v1/payments`
- `GET /api/v1/payments/{id}`

## Regras de Negócio
- Um aluno possui no máximo um plano.
- Um treino pode estar associado a vários alunos.
- Pagamento tem data/hora gerada automaticamente no registro.
- Não é possível excluir treino associado a alunos.

## Observações
- Controllers usam DTOs de entrada e saída.
- Coleções usam `LAZY`.
- Códigos HTTP: 201 em `POST`, 204 em `DELETE` e inativação, 200 nos demais.
