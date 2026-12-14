# Pontifícia Universidade Católica de Minas Gerais
**Bacharelado em Engenharia de Software – Campus Lourdes**
**Programação Modular**
**Prof. João Caram – Semestre 2/2026**
**Simulado 2 (Inédito) — Padrão Prova 3 – Valor: 25 pontos**

**Nome:** ____________________________________________________ **Nota:** _______

---

## Parte 1 — Contexto Inicial

Ao longo da disciplina, iniciamos o sistema de um espaço de coworking com as classes **Membro** e **Reserva**. Cada membro possui nome, CPF e uma lista de suas reservas (`LinkedList<Reserva>`). Cada reserva registra a data/hora de check-in (`LocalDateTime`) e check-out (`LocalDateTime`), sendo capaz de informar a duração em minutos (`duracao()`) e se ocorreu em uma data (`ehNaData(LocalDate)`). Ao fazer check-in, o membro deve garantir que não haja nenhuma reserva anterior ainda em aberto (`duracao() == 0`), lançando `IllegalStateException` caso contrário, e retornar a quantidade total de reservas.

```text
+------------------------------------------+      +------------------------------------------+
|                  Membro                  |      |                 Reserva                  |
+------------------------------------------+      +------------------------------------------+
| - nome: String                           | 1  * | - checkIn: LocalDateTime                 |
| - cpf: String                            |----->| - checkOut: LocalDateTime                |
| - reservas: List<Reserva>                |      +------------------------------------------+
+------------------------------------------+      | + registrarCheckOut(): int               |
| + registrarCheckIn(): int                |      | + duracao(): int                         |
| + reservouNoDia(data: LocalDate): boolean|      | + ehNaData(data: LocalDate): boolean     |
+------------------------------------------+      +------------------------------------------+
```

**1)** Escreva o código para o método `registrarCheckIn()` na classe `Membro`. **(3 pontos)**

---

## Parte 2 — Novo Sistema: "Xulambs Work"

O coworking precisa expandir seu sistema com duas novas regras: primeiro, a diferenciação do acesso de **mensalistas** e **diaristas**. Como um membro pode trocar entre esses planos a qualquer momento, deve ser possível alterar seu plano dinamicamente. Um **mensalista** tem direito a emitir até **3 passes** por mês para convidados. A segunda regra é a existência do **passe**: um **diarista** só pode registrar sua reserva se possuir um passe não utilizado e dentro do prazo de validade, que varia conforme o tipo (**SEMANAL** de 7 dias ou **DIARIO** de 1 dia a partir da emissão). O **Coworking** gerencia seus membros (indexados pelo CPF) e todas as reservas, devendo gerar relatórios de membros filtrados por condições escolhidas pelo usuário (como membros que reservaram em uma **data específica** ou que possuem mais de **N reservas**) e calcular a **média de duração das reservas** já finalizadas (`duracao() > 0`).

**2)** Modele o **diagrama de classes UML completo** para o problema proposto (sem construtores nem get/set). **(10 pontos)**

**3)** Considerando seu modelo em (2), escreva os códigos responsáveis por: **(4 pontos cada)**
- **a)** *Registrar a reserva* de um **diarista**, validando se ele possui passe disponível, válido e não usado (lançando `IllegalStateException` caso contrário).
- **b)** *Gerar o relatório de membros* no **Coworking** utilizando `Predicate<Membro>` e `Stream`, além dos dois predicados: (i) membros que reservaram em uma **data escolhida** e (ii) membros com mais de **N reservas**.
- **c)** *Calcular a média de duração das reservas* no **Coworking** utilizando `Stream` (`duracao() > 0`).

---
---

# Gabarito Comentado (Só olhe após resolver!)

### 1) `Membro.registrarCheckIn()`
```java
public int registrarCheckIn() {
    if (!reservas.isEmpty() && reservas.getLast().duracao() == 0) {
        throw new IllegalStateException("Há reserva em aberto");
    }
    Reserva r = new Reserva();
    reservas.addLast(r);
    return reservas.size();
}
```

### 2) UML Completa
- `«interface» IPlano`: `+ registrarReserva(): Reserva`
- `Membro`: `- plano: IPlano`, `+ mudarPlano(plano: IPlano): boolean`, `+ quantReservas(): int`
- `Mensalista ..|> IPlano`: `- MAX_PASSES: int = 3`, `- passesNoMes: int`, `+ emitirPasse(para: Diarista): void`
- `Diarista ..|> IPlano`: `- passes: List<Passe>`, `+ receberPasse(passe: Passe): int`
- `Passe`: `- dataEmissao: LocalDate`, `- validade: EValidade`, `- usado: boolean`, `+ usarPasse(): boolean`, `- verificarValidade(): boolean`
- `«enum» EValidade`: `SEMANAL(7)`, `DIARIO(1)`, `- prazo: int`, `+ valido(data: LocalDate): boolean`
- `Coworking`: `- membros: Map<Integer, Membro>`, `- reservas: List<Reserva>`, `+ relatorioMembros(cond: Predicate<Membro>): String`, `+ mediaDuracao(): double`

### 3a) `Diarista.registrarReserva()`
```java
public Reserva registrarReserva() {
    if (passes.isEmpty()) {
        throw new IllegalStateException("Membro não possui passes.");
    }
    Passe passe = passes.getLast();
    if (!passe.usarPasse()) {
        throw new IllegalStateException("Passe inválido ou já utilizado!");
    }
    return new Reserva();
}
```

### 3b) `Coworking.relatorioMembros(Predicate<Membro> cond)`
```java
public String relatorioMembros(Predicate<Membro> cond) {
    return membros.values().stream()
        .filter(cond)
        .map(m -> m.toString())
        .reduce((m1, m2) -> m1 + "\n" + m2)
        .orElse("Sem membros com estas características");
}
// Predicados:
Predicate<Membro> porData = m -> m.reservouNoDia(dataEscolhida);
Predicate<Membro> porQtd = m -> m.quantReservas() > valorN;
```

### 3c) `Coworking.mediaDuracao()`
```java
public double mediaDuracao() {
    return reservas.stream()
        .filter(r -> r.duracao() > 0)
        .mapToDouble(r -> r.duracao())
        .average()
        .orElse(0);
}
```
