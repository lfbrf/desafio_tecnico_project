Desafio Técnico - API REST com Spring Boot (Java 21) + Frontend React (Vite)
========================================================================

Conteúdo do ZIP:
- backend/ : projeto Spring Boot (Maven)
- frontend/: Vite + React app
- docker-compose.yml : backend + frontend + postgres

Como rodar (pré-requisitos: docker & docker-compose):
1. Na raiz onde está o docker-compose.yml:
   docker compose up --build

2. Backend estará em: http://localhost:8080
   - Swagger UI: http://localhost:8080/swagger-ui.html

3. Frontend estará em: http://localhost:3000

Observações / notas:
- O backend está minimal e serve como ponto de partida. Ajuste validações, testes e camadas conforme desejar.
- Para rodar local sem Docker, você precisa do Maven e JDK 21. Rode `mvn -f backend/ package` e execute o jar.
