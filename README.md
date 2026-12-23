# API de Conta Bancária

API REST feita com Spring Boot para consultar saldo, registrar depósitos e saques,
ver o histórico de movimentações e consultar quanto recebeu e quanto tirou da conta.

## Tecnologias

- Java 27
- Spring Boot 4.1.4
- Spring Data JPA + H2 (banco em memória)
- Maven
- Postman

## Padrões de Projeto

### Singleton
Os beans gerenciados pelo Spring (`@Service`, `@RestController`, `@Component`)
têm uma única instância por aplicação.

### Strategy
`OperacaoStrategy` define o método `aplicar`. `DepositoStrategy` soma ao saldo e
`SaqueStrategy` subtrai (validando saldo insuficiente). O `ContaService` escolhe a
estratégia pelo nome recebido.

### Facade
`ContaService` concentra a lógica: busca a conta, aplica a estratégia, salva e
registra a movimentação. O controller só chama o service.

### Repository
`ContaRepository` e `MovimentacaoRepository` (Spring Data JPA) fazem o acesso ao H2.

## Endpoints

| Método | URL | Descrição |
|--------|-----|-----------|
| POST | `/contas?nomeTitular=Maria` | Cria conta |
| GET | `/contas/{id}` | Consulta saldo |
| POST | `/contas/{id}/movimentar?tipo=deposito&valor=100` | Depósito ou saque |
| GET | `/contas/{id}/movimentacoes` | Histórico |
| GET | `/contas/{id}/resumo` | Saldo, total recebido e total sacado |

## Como rodar

```bash
.\mvnw.cmd spring-boot:run
```

## Como testar no Postman

1. `POST http://localhost:8080/contas?nomeTitular=Maria`
2. `POST http://localhost:8080/contas/1/movimentar?tipo=deposito&valor=200`
3. `POST http://localhost:8080/contas/1/movimentar?tipo=saque&valor=50`
4. `GET http://localhost:8080/contas/1/resumo`

Resposta esperada no passo 4:

```json
{
  "saldo": 150.0,
  "totalRecebido": 200.0,
  "totalSacado": 50.0
}