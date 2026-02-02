# AI Notes — Dungeon (AI-Assisted Dev)

## Data
- 2026-02-02

## Missão do Dia
Criar um healthcheck simples no backend para validar o fluxo Controller + Teste + Build.

## Rotina Fixa

### Planejar
- Tarefa: Criar endpoint GET `/api/health`
- Critérios de aceite:
    - Retornar HTTP 200
    - Retornar JSON `{ "status": "ok" }`
    - Ter 1 teste automatizado de controller
- Plano (PR pequeno):
    - Criar `HealthController`
    - Criar `HealthControllerTest`
- Riscos/assunções:
    - Sem banco
    - Sem autenticação
    - Apenas camada Controller

### Implementar
- O que foi feito:
    - Criado controller REST com endpoint `/api/health`
    - Retorno em JSON usando `Map`
- Prompt(s) usados:
    - “Crie um teste de controller em Spring Boot usando JUnit 5 e MockMvc para o endpoint GET `/api/health`…”
- Decisões:
    - Usar `Map` para retorno JSON no MVP → simplicidade
    - Usar prefixo `/api` → padrão de API

### Validar
- Comandos rodados:
    - `./mvnw test`
- Resultados:
    - BUILD SUCCESS
    - Teste de controller passou validando status 200 e JSON esperado
- Bugs encontrados / correções:
    - Nenhum

### Evidenciar
- Link do PR:
    - (preencher após abrir PR)
- Evidências:
    - Log do Maven com BUILD SUCCESS
- Próximo passo:
    - Dia 02: Healthcheck no frontend consumindo `/api/health`