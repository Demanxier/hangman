# Hangman — Jogo da Forca no Terminal em Java

![Java](https://img.shields.io/badge/Java-21-007396?style=flat-square&logo=openjdk&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-Kotlin%20DSL-02303A?style=flat-square&logo=gradle&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-blue?style=flat-square)

Implementação em **Java** (com **Gradle Kotlin DSL**) do clássico jogo da forca no terminal, separando estado do jogo (`HangmanGame`, `HangmanGameStatus`), controle de caracteres revelados (`HangmanChar`) e exceções customizadas para letra repetida (`LetterAlreadyInputtedException`) ou tentativa após o fim da partida (`GameIsFinishedException`).

## Como rodar

A palavra secreta é passada como argumento de linha de comando ao iniciar o jogo (uma letra por argumento, conforme a entrada do `Main`):

```bash
git clone https://github.com/Demanxier/hangman.git
cd hangman

./gradlew classes
java -cp build/classes/java/main com.demanxier.hangman.Main j a v a
```

## Estrutura

```text
src/main/java/com/demanxier/hangman/
├── Main.java
├── exception/
│   ├── GameIsFinishedException.java
│   └── LetterAlreadyInputtedException.java
└── model/
    ├── HangmanChar.java
    ├── HangmanGame.java
    └── HangmanGameStatus.java
```

## Licença

MIT — veja [LICENSE](LICENSE).
