# Pontifícia Universidade Católica de Minas Gerais
**Bacharelado em Engenharia de Software – Campus Lourdes**
**Programação Modular**
**Prof. João Caram – Semestre 2/2026**
**Simulado 3 (Sem Gabarito) — Padrão Prova 3 – Valor: 25 pontos**

---

## Parte 1 — Contexto Inicial

Ao longo da disciplina, iniciamos o sistema de uma biblioteca com as classes **Leitor** e **Emprestimo**. Cada leitor possui nome, matrícula e uma lista de empréstimos (`LinkedList<Emprestimo>`). Cada empréstimo registra a data e hora de retirada (`LocalDateTime`) e de devolução (`LocalDateTime`), informando a duração em horas (`duracaoHoras()`) e se ocorreu em uma data (`ehNaData(LocalDate)`). Ao registrar uma retirada, o leitor deve garantir que não haja nenhum empréstimo anterior ainda em aberto (`duracaoHoras() == 0`), lançando `IllegalStateException` caso contrário, e retornar a quantidade total de empréstimos.

```text
+------------------------------------------+      +------------------------------------------+
|                  Leitor                  |      |                Emprestimo                |
+------------------------------------------+      +------------------------------------------+
| - nome: String                           | 1  * | - retirada: LocalDateTime                |
| - matricula: String                      |----->| - devolucao: LocalDateTime               |
| - emprestimos: List<Emprestimo>          |      +------------------------------------------+
+------------------------------------------+      | + registrarDevolucao(): int              |
| + registrarRetirada(): int               |      | + duracaoHoras(): int                    |
| + retirouNoDia(data: LocalDate): boolean |      | + ehNaData(data: LocalDate): boolean     |
+------------------------------------------+      +------------------------------------------+
```

**1)** Escreva o código para o método `registrarRetirada()` na classe `Leitor` (no arquivo `Simulado3.java`). **(3 pontos)**

---

## Parte 2 — Novo Sistema: "Xulambs Books"

A biblioteca precisa expandir seu sistema com duas novas regras: primeiro, a diferenciação da retirada de livros entre **assinantes** e **visitantes**. Como um leitor pode trocar entre esses papéis a qualquer momento, deve ser possível alterar seu perfil dinamicamente. Um **assinante** tem direito a emitir até **2 cupons** por mês para visitantes. A segunda regra é a existência do **cupom**: um **visitante** só pode autorizar uma retirada se possuir um cupom não utilizado e dentro do prazo de validade, que varia conforme o tipo (**CURTO** de 7 dias ou **ESTENDIDO** de 15 dias a partir da data de emissão). A **Biblioteca** gerencia seus leitores (indexados pela matrícula em um `HashMap`) e todos os empréstimos realizados, devendo gerar relatórios de leitores filtrados por condições escolhidas pelo usuário (como leitores que retiraram em uma **data específica** ou que possuem mais de **N empréstimos**) e calcular a **média de duração dos empréstimos** já finalizados (`duracaoHoras() > 0`).

**2)** Modele o **diagrama de classes UML completo** para o problema proposto (sem construtores nem get/set). **(10 pontos)**

**3)** Considerando seu modelo em (2), implemente em `Simulado3.java`: **(4 pontos cada)**
- **a)** *Autorizar a retirada* de um **visitante**, validando se ele possui cupom disponível, válido e não usado (lançando `IllegalStateException` caso contrário).
- **b)** *Gerar o relatório de leitores* na **Biblioteca** utilizando `HashMap.values().stream()`, `filter(Predicate<Leitor>)`, `map`, `reduce` e `orElse`, além dos dois predicados: (i) leitores que retiraram em uma **data escolhida** e (ii) leitores com mais de **N empréstimos**.
- **c)** *Calcular a média de duração dos empréstimos* na **Biblioteca** utilizando `stream()`, `filter`, `mapToDouble`, `average()` e `orElse(0)`.
