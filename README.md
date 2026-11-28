# 🏋️ Sistema de Academia

Sistema de matrícula de alunos para uma academia, desenvolvido em **Java** como parte dos meus estudos.
O projeto evolui versão por versão, do terminal até uma aplicação Full Stack.

## 📌 Versão atual: v1

Simula a matrícula de **um aluno**: escolha do plano, aplicação de descontos e resumo com os valores do contrato.

### Regras de negócio
- **R1:** idade mínima de 14 anos
- **R2:** planos disponíveis: Mensal (R$ 120/mês), Trimestral (R$ 100/mês) e Anual (R$ 80/mês)
- **R3:** 20% de desconto na mensalidade para menores de 18 ou pessoas com 60 anos ou mais
- **R4:** personal trainer opcional: + R$ 50/mês (sem desconto)
- **R5:** taxa de matrícula de R$ 30 (plano anual é isento)

### Exemplo de execução
```
===== RESUMO DA MATRÍCULA =====
Aluno: Kaiky Pieper
Plano: Trimestral (3 meses)
Mensalidade do plano: R$ 100,00
Desconto por idade: R$ 0,00
Personal trainer: R$ 50,00
Mensalidade final: R$ 150,00
Taxa de matrícula: R$ 30,00
Total do contrato: R$ 480,00
===============================
```

## 🛠️ Tecnologias
- Java 25
- IntelliJ IDEA

## ▶️ Como executar
1. Clone o repositório
2. Abra a pasta no IntelliJ IDEA
3. Execute a classe `Academia`

## 🗺️ Próximas versões
- [x] **v1:** matrícula de um aluno
- [ ] **v2:** menu para matricular vários alunos, com relatório do dia
- [ ] **v3:** código organizado em métodos
- [ ] **v4:** Orientação a Objetos (classes `Aluno`, `Plano`, `Matricula`)
- [ ] **v5:** banco de dados com PostgreSQL
- [ ] **v6:** API REST com Spring Boot
- [ ] **v7:** interface web com React

## 👤 Autor
Kaiky Pieper Rodrigues: estudante de Sistemas de Informação