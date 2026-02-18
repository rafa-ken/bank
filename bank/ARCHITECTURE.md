# Estrutura do Projeto - Account Module

## Nova Arquitetura

```
account/
├── controller/      # Controladores REST (API endpoints)
├── dto/            # Data Transfer Objects (objetos de transferência)
├── entity/         # Entidades do domínio (mapeadas no banco)
├── mapper/         # Conversores entre Entity e DTO
├── repository/     # Repositórios de acesso a dados
└── service/        # Lógica de negócio
```

## Pacotes

### Entity
- **Account.java** - Entidade principal que representa uma conta bancária no MongoDB

### DTO
- **AccountDTO.java** - DTO para retornar dados da conta
- **CreateAccountRequest.java** - DTO para criar nova conta
- **DepositRequest.java** - DTO para operação de depósito

### Mapper
- **AccountMapper.java** - Converte entre Account (Entity) e AccountDTO

### Controller
- **AccountController.java** - Endpoints REST para operações de conta

### Service
- **AccountService.java** - Lógica de negócio das operações de conta

### Repository
- **AccountRepository.java** - Interface para acesso ao MongoDB

## Mudanças Realizadas

1. ✅ Renomeado pacote `model` para `entity`
2. ✅ Criado pacote `dto` com DTOs apropriados
3. ✅ Criado pacote `mapper` para conversão Entity ↔ DTO
4. ✅ Atualizado Controller para usar DTOs ao invés de Entities
5. ✅ Atualizado Service para retornar DTOs
6. ✅ Todas as importações atualizadas corretamente

