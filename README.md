# Projeto simples com Redis

Este projeto é uma aplicação Spring Boot que demonstra o uso de Redis como camada de cache em conjunto com PostgreSQL para persistir os dados. A API permite gerenciar produtos e aproveitar o cache para otimizar consultas por id.

## 📌 Objetivo do projeto

Mostrar como integrar:

- Spring Boot
- Spring Data JPA
- PostgreSQL
- Redis
- Cache com anotações do Spring

## 🛠️ Tecnologias usadas

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA

## Quick Start

Suba os serviços (Postgres + Redis) e rode a aplicação:

```bash
docker compose up -d
```

A API estará em `http://localhost:8080`.

## Endpoints

- GET `/produtos/{id}` — busca produto (cacheado)
- POST `/produtos` — cria produto
- PUT `/produtos/{id}` — atualiza produto (evicção de cache)


## Configuração

Padrões em `src/main/resources/application.properties`:

- `spring.datasource.url=jdbc:postgresql://localhost:5432/aula_redis`
- `spring.datasource.username=postgres`
- `spring.datasource.password=12345678`
- `spring.data.redis.host=localhost`
- `spring.data.redis.port=6379`

Altere conforme necessário.

## Observações

- A busca por ID usa cache no Redis via `@Cacheable` e `@CacheEvict` nas atualizações.
- Health check: `GET /actuator/health` (Actuator).