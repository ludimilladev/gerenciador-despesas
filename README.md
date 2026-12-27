# Gerenciador de Despesas

Uma aplicação de terminal que te ajuda a gerenciar suas receitas, despesas e acompanhar o saldo.

## Limitações
- Por enquanto, os dados ficam em memória e se perdem ao fechar o programa.

## Funcionalidades
- Registrar entradas/saídas de dinheiro
- Listar movimentações financeiras
- Consultar saldo atual
- Fazer um resumo das finanças

## Tecnologias
- java

## Como rodar
Requisito: JDK 21

```bash
git clone https://github.com/ludimilladev/gerenciador-despesas.git
cd gerenciador-despesas
javac src/*.java -d out
java -cp out Main
```

## Próximos passos
- [ ] Editar movimentação
- [ ] Remover movimentação
- [ ] Desenvolver API com Spring Boot
- [ ] Persistir os dados em um banco PostgreSQL
- [ ] Criar front-end

## O que aprendi
- POO em Java
- modificadores de acesso
- Uso do enum para tipos de movimentação
- BigDecimal para valores em dinheiro
- Separação das regras de negócio em uma camada de serviço
