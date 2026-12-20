# ms-patua-auth

Serviço de autenticação, cadastro PF (18+ e CPF) e PJ (CNPJ alfanumérico sem exigir representante PF), login (e-mail/senha e Google), recuperação de acesso e emissão de tokens.

Usa o banco PostgreSQL compartilhado `patua` (tabelas `user_auth` e `refresh_tokens`), cujas migrações Flyway ficam centralizadas no `ms-patua-core`.

## Execução local

1. Suba a infraestrutura na raiz do workspace (`docker compose up -d`).
2. Copie `.env.example` para `.env` se precisar sobrescrever valores locais.
3. Rode `mvn spring-boot:run`.

Swagger UI: `http://localhost:8081/swagger-ui.html`
Health: `http://localhost:8081/actuator/health`
