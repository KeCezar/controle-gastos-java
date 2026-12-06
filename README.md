# Sistema de Controle de Gastos (POO - Java)

Aplicação de console desenvolvida em Java puro para gerenciamento de receitas, despesas e controle de saldo, aplicando conceitos de Programação Orientada a Objetos.

## Estrutura de Pacotes

- `app`: Classe principal (`Main.java`) com o roteiro de demonstração e casos de teste.
- `modelo`: Entidades de domínio (`Transacao`, `Receita`, `Despesa`, `Categoria`, `Titular`, `TipoTransacao`) e interface `Imprimivel`.
- `servico`: Regras de negócio da `Conta` e validações (`ValidadorTransacao`).
- `repositorio`: Persistência em memória utilizando Generics (`Repositorio<T>`).
- `excecoes`: Hierarquia de exceções de domínio (`ControleGastosException` e subclasses).
- `util`: Utilitários estáticos de formatação (`FormatadorMoeda`).

## Como Compilar e Executar (Linha de Comando)

Certifique-se de ter o JDK (Java 17+) instalado. Na pasta raiz do projeto (`ControleGastos/`), execute:

### 1. Compilação
```bash
javac -encoding UTF-8 -d bin src/excecoes/*.java src/modelo/*.java src/repositorio/*.java src/util/*.java src/servico/*.java src/app/*.java
```

### 2. Execução
```bash
java -cp bin app.Main
```


Certifique-se de ter o JDK (Java 17+) instalado. Na pasta raiz do projeto (`ControleGastos/`), execute:

### 1. Compilação
```bash
javac -d bin src/excecoes/*.java src/modelo/*.java src/repositorio/*.java src/util/*.java src/servico/*.java src/app/*.java
```

### 2. Execução
```bash
java -cp bin app.Main
```

## Integrantes do Grupo
- Henrique Nehring Von Glehn 252023320
- João Rocha De Almeida 261043570
- Paulo César Borges Damasceno 252024220
- Luís Felipe Sousa França 251040677
