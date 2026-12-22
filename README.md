# Controle Financeiro em Java

Aplicação de terminal que simula uma conta bancária, com acesso por senha, registro de entradas e saídas e investimento a partir do saldo.

> **Projeto de estudo.** Todos os dados monetários são fictícios. O programa não se conecta a bancos nem movimenta dinheiro de verdade.

## Funcionalidades

| Opção | O que faz | Regra aplicada |
|---|---|---|
| Acesso | Pede a senha antes de abrir o menu | Repete o pedido até a senha estar correta |
| 1. Status da conta | Mostra titular, tipo de conta, saldo e valor investido | Avisa quando o saldo está negativo |
| 2. Registrar entrada | Soma um ganho ao saldo | Aceita apenas valores maiores que zero |
| 3. Registrar saída | Desconta um gasto do saldo | Aceita apenas valores maiores que zero |
| 4. Investir | Transfere parte do saldo para os investimentos | O valor deve ser positivo e não pode passar do saldo |
| 5. Sair | Encerra o programa | |

## Onde usar

O programa roda em qualquer computador com o JDK instalado (versão 11 ou superior), seja pelo terminal ou por uma IDE como o IntelliJ IDEA.

## Como usar

Baixe o projeto pelo botão **Code > Download ZIP** ou clone o repositório.

**Pelo terminal**, dentro da pasta do projeto:

```bash
java src/Main.java
```

**Pelo IntelliJ IDEA**, abra a pasta do projeto, selecione `src/Main.java` e clique em **Run**.

A senha de demonstração é `1234`. Em computadores configurados em português, use vírgula nos centavos (`10,50`).

## Exemplo

```text
Digite sua senha para entrar no banco:
1234
Bem vindo Fabrício!
1- Acessar status da conta
2- Registrar entradas (ganhos)
3- Registrar saídas (gastos)
4- Adicionar investimento
5- Sair
Escolha uma opção de 1 a 5:
1

***********************************************************

Nome: Fabrício Castilho Gabriel Buelta
Tipo de conta: Corrente
Saldo atual: 2500.0 Reais
Valor investido: 5000.0 Reais

***********************************************************
```

## Tecnologias e conceitos

Java, com `Scanner` para entrada de dados, estruturas condicionais (`if`, `else if`, `else`), laços `while` e validação do que o usuário digita.

## O que aprendi resolvendo problemas

**Separar responsabilidades.** Eu usava um único `while` para conferir a senha e repetir o menu, e uma senha errada fechava o programa. Dividi em dois laços.

**Controlar a saída de um laço.** Uma opção inválida encerrava o menu, e um `break` usado para barrar um investimento derrubava o programa inteiro. Corrigi a condição do `while` e troquei o `break` por `else`.

**Manter os valores consistentes.** O investimento não saía do saldo e valores negativos invertiam a operação. Passei a descontar o valor e a validar cada entrada.

**Revisar o impacto de uma mudança.** Ao passar o menu de quatro para cinco opções, precisei atualizar todos os pontos do código que dependiam da numeração.

## Limitações atuais

Os dados ficam só na memória e voltam ao valor inicial quando o programa é fechado. A senha está escrita no próprio código, o que só é aceitável em uma demonstração. Digitar texto onde se espera um número interrompe a execução.

## Autor

**Fabrício Castilho Gabriel Buelta**, futuro back-end engineer Java.

GitHub: [fabasDev](https://github.com/fabasDev)
