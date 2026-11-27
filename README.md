# 500 Algoritmos Resolvidos em Kotlin

Resolução dos algoritmos do livro *Introdução à Programação: 500 Algoritmos Resolvidos* (Anita Lopes),
traduzidos do pseudocódigo do livro para Kotlin.

## Estrutura
- Uma pasta por bloco de 10 questões: `bloco_001_a_010/`, `bloco_011_a_020/`, ...
- Um arquivo por questão (`Questao001.kt`), cada um com seu próprio `package` e `fun main()`.
  Para rodar, abra o arquivo no IntelliJ e clique no ícone de executar ao lado do `main`.
- Requer Kotlin 1.6 ou superior (usa `readln()`). Use ponto como separador decimal ao digitar números reais.

## Fluxo de commits (lotes de 10)
```
./commit_bloco.sh 1 10 "Aprendizado: ..."
```
As mensagens sugeridas de cada bloco estão em `mensagens_de_commit.md`.
