# 🧮 Scientific Calculator - Testes Unitários

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![JUnit 5](https://img.shields.io/badge/JUnit%205-25A162?style=for-the-badge&logo=junit5&logoColor=white)](https://junit.org/junit5/)
[![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)

Este repositório contém o código-fonte do projeto **Scientific Calculator**, desenvolvido para o **Teste de Performance 1 (TP1)** da disciplina de backend.

O projeto consiste na implementação de uma calculadora científica em Java, acompanhada de uma suíte de **testes unitários utilizando JUnit 5**, com o objetivo de validar operações matemáticas básicas, avançadas e trigonométricas, além do tratamento de situações inválidas por meio de exceções.

---
## 🚀 Tecnologias Utilizadas

O projeto foi desenvolvido utilizando as seguintes tecnologias:

- **Java**: Linguagem de programação utilizada na implementação da calculadora.
- **JUnit 5**: Framework utilizado para criação e execução dos testes unitários.
- **Maven**: Ferramenta utilizada para gerenciamento de dependências e construção do projeto.
- **Maven Wrapper**: Permite executar o Maven sem a necessidade de uma instalação global.
- **IntelliJ IDEA / IDE Java**: Ambiente utilizado para desenvolvimento e execução dos testes.
---
## ✨ Funcionalidades

A classe `ScientificCalculator` disponibiliza operações matemáticas básicas, avançadas e trigonométricas.

### ➕ Operações Básicas

- **Adição**: Soma de dois números.
- **Subtração**: Subtração de dois números.
- **Multiplicação**: Multiplicação de dois números.
- **Divisão**: Divisão entre dois números, com tratamento para divisão por zero.

### 🔬 Operações Avançadas

- **Potência**: Elevação de um número a determinado expoente.
- **Raiz quadrada**: Cálculo da raiz quadrada de um número.
- **Logaritmo natural**: Cálculo do logaritmo utilizando `Math.log()`.

### 📐 Operações Trigonométricas

- **Seno**: Cálculo do seno de um ângulo informado em graus.
- **Cosseno**: Cálculo do cosseno de um ângulo informado em graus.
---
## 🧪 Testes Unitários

O projeto possui uma suíte de testes desenvolvida com **JUnit 5**, utilizando diferentes recursos do framework.

### Testes de Operações Básicas

São realizados testes para verificar:

- Soma de dois números.
- Subtração de dois números.

### Testes de Exceções

São validadas situações inválidas que devem gerar `IllegalArgumentException`:

- Divisão por zero.
- Cálculo de raiz quadrada de número negativo.

Além da verificação do tipo da exceção, os testes também verificam se a mensagem retornada está correta.

### Testes de Operações Avançadas

São realizados testes para:

- Cálculo da raiz quadrada.
- Cálculo do logaritmo natural.

Os testes utilizam margem de tolerância quando necessário para comparar resultados de operações com números decimais.

### Testes Parametrizados

O cálculo do seno é validado utilizando o recurso de **testes parametrizados do JUnit 5**, através de `@ParameterizedTest` e `@CsvSource`.

São testados diferentes ângulos:

- `0°`
- `30°`
- `45°`
- `90°`
- `180°`

Isso permite validar o mesmo comportamento utilizando diferentes conjuntos de valores de entrada.

---
## 📂 Estrutura do Projeto

```text
Leticia_Ferreira_Augusto_Alves_Gomes_DR3_TP1/
│
├── .mvn/
│   └── wrapper/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── br/edu/infnet/leticia/model/domain/
│   │   │       └── ScientificCalculator.java
│   │   │
│   │   └── resources/
│   │
│   └── test/
│       └── java/
│           └── br/edu/infnet/leticiaTP1/
│               └── ScientificCalculatorTest.java
│
├── .gitattributes
├── .gitignore
├── .project
├── mvnw
├── mvnw.cmd
└── pom.xml
```
---
## 📌 Principais arquivos
- **ScientificCalculator.java:** Classe responsável pela implementação das operações matemáticas.
- **ScientificCalculatorTest.java:** Classe responsável pelos testes unitários da calculadora.
- **pom.xml:** Arquivo responsável pelo gerenciamento das dependências e configurações do projeto Maven.
- **mvnw / mvnw.cmd:** Maven Wrapper para execução do projeto sem necessidade de instalação global do Maven.
---
##🧩 Conceitos Aplicados

Durante o desenvolvimento foram aplicados conceitos importantes de desenvolvimento e testes de software:

- Programação Orientada a Objetos.
- Testes unitários.
- JUnit 5.
- Testes parametrizados.
- Validação de exceções.
- Organização de testes utilizando o padrão Setup, Execution e Assertion.
- Uso de @BeforeEach para inicialização dos testes.
- Uso de assertEquals para validação de resultados.
- Uso de assertThrows para validação de exceções.
- Uso de @DisplayName para identificação dos testes.
- Uso de @CsvSource para fornecimento de múltiplos casos de teste.
---
## ⚙️ Como Executar o Projeto

### Pré-requisitos

Para executar o projeto, é necessário possuir:

JDK instalado.
Uma IDE compatível com projetos Java, como IntelliJ IDEA ou Eclipse.

---
## ▶️ Executando os Testes

1. Clone o repositório:

  ```git clone https://github.com/LeticiaFAAGomes/Leticia_Ferreira_Augusto_Alves_Gomes_DR3_TP1.git```

2. Entre no diretório do projeto:

  ```cd Leticia_Ferreira_Augusto_Alves_Gomes_DR3_TP1```

3. Execute os testes utilizando o Maven Wrapper.
---
📊 Cobertura dos Testes

Os testes implementados verificam diferentes comportamentos da calculadora:

- Categoria	Operação / Cenário	Tipo de Teste
- Operações básicas	Adição	Teste unitário
- Operações básicas	Subtração	Teste unitário
- Exceções	Divisão por zero	Teste de exceção
- Exceções	Raiz de número negativo	Teste de exceção
- Operações avançadas	Raiz quadrada	Teste unitário
- Operações avançadas	Logaritmo	Teste unitário
- Trigonometria	Seno	Teste parametrizado

---

# 👩‍💻 Autora

**Letícia Gomes**

Projeto desenvolvido para o **Teste de Performance 1 (TP1)** da disciplina de **Projeto de Bloco**, aplicando conceitos de **Programação Orientada a Objetos**, **testes unitários**, **JUnit 5**, **testes parametrizados**, **validação de exceções** e **Maven**.

---
