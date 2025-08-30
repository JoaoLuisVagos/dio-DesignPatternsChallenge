# Design Patterns Challenge - Strategy

Este projeto é uma demonstração prática do **Padrão de Projeto Strategy** em Java.

## 📝 Descrição

Criamos uma **Calculadora** que pode realizar diferentes operações matemáticas (soma, subtração, multiplicação e divisão).
Cada operação é implementada como uma **estratégia** diferente, que pode ser trocada em tempo de execução.

## 🚀 Padrão Aplicado

* **Strategy**: Permite definir uma família de algoritmos, encapsulá-los e torná-los intercambiáveis.
* Neste caso, cada operação matemática (adição, subtração, multiplicação e divisão) é uma estratégia.

## 📂 Estrutura

```
src/
 ├── Main.java
 └── strategy/
     ├── OperationStrategy.java
     ├── Addition.java
     ├── Subtraction.java
     ├── Multiplication.java
     ├── Division.java
     └── Calculator.java
```

## ▶️ Como Executar

1. Compile o projeto:

   ```bash
   javac src/*.java src/strategy/*.java
   ```
2. Execute o programa:

   ```bash
   java -cp src Main
   ```

## ✅ Saída Esperada

```
10 + 5 = 15.0
10 - 5 = 5.0
10 * 5 = 50.0
10 / 5 = 2.0
```
