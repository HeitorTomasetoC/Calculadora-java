# Calculadora Java

Calculadora com visual retrô, desenvolvida em Java com Swing.

![Calculadora](print-calculadora.png)

## Funcionalidades

- Soma, subtração, multiplicação e divisão
- Contas seguidas e números decimais
- Apagar o último dígito (`←`) e limpar tudo (`C`)
- Mensagem de erro na divisão por zero
- Tema preto e âmbar, com ícone próprio

## Estrutura

| Classe | Função |
|---|---|
| `Main` | Ativa o tema e abre a janela |
| `Janela` | Monta a janela |
| `Visor` | Exibe os números |
| `PainelBotoes` | Cria os botões |
| `Controlador` | Trata os cliques |
| `Logica` | Faz os cálculos |
| `TemaRetro` | Define as cores |

## Como executar

Requer o JDK instalado. Na pasta do projeto:

```
javac *.java
java Main
```

---

Heitor Tomaseto · [LinkedIn](https://www.linkedin.com/in/heitor-tomaseto-qa) · [GitHub](https://github.com/HeitorTomasetoC)
