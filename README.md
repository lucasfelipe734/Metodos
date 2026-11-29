# Exercícios de métodos

Exercícios introdutórios de métodos, laços e aritmética em Java: fatorial, tabuada, potência inteira e uma estimativa de juros compostos.

## Requisitos

JDK 17 ou superior. Não há dependências externas.

## Compilar e testar

```sh
javac -encoding UTF-8 -Xlint:all -d out Metodo1.java MethodsExercises.java ex1.java test/MethodsExercisesTest.java
java -ea -cp out MethodsExercisesTest
```

## Executar

```sh
java -cp out MethodsExercises
java -cp out Metodo1
```

O nome antigo `ex1` continua disponível como ponto de entrada compatível e delega para `MethodsExercises`.

## Regras e limites

- Fatorial usa `BigInteger` e aceita valores de 0 a 10.000.
- Potência usa base inteira e expoente de 0 a 1.000.
- A idade de referência do exercício é escolhida explicitamente (60 ou 65) e não representa regra legal de aposentadoria.
- O exercício de juros usa uma taxa fixa hipotética de 1% ao mês. O resultado é didático e não constitui oferta financeira.
- A entrada monetária aceita formato brasileiro como `1.234,56`; confira a validação antes de usar outros formatos.
