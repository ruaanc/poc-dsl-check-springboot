# Prova de Conceito - JCheck em Spring Boot

Este projeto é uma **prova de conceito** que demonstra a utilização de uma DSL de verificação de testes (`JCheck`) 
integrada a um projeto Spring Boot. O objetivo é validar a execução de testes unitários utilizando a ferramenta proposta.

## Pré-requisitos

- Java 17 (ou versão compatível com o projeto)
- IntelliJ IDEA ou outra IDE compatível com Maven
- Maven 3.x

## Como Executar

### 1. Pelo IntelliJ IDEA

1. Abra o projeto no IntelliJ.
2. Navegue até o arquivo de teste: 

```
src/test/java/com/example/ecommerce/check/CheckTest.java
```

3. Clique com o botão direito sobre a classe `CheckTest` e selecione **Run 'CheckTest'**. 

### 2. Pelo Maven

Execute o seguinte comando no terminal na raiz do projeto:

```bash
mvn clean test -Dtest=CheckTest#dynamicCheckTests
```
## Estrutura do Projeto

```
src/
├── main/
│   └── java/com/example/ecommerce/...
└── test/
└── java/com/example/ecommerce/check/CheckTest.java
```
