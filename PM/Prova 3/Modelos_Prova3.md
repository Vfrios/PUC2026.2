# Modelos Oficiais — Prova 3 (Prof. João Caram)

## 1. Estrutura da Prova (25 pontos)
- **Parte 1 — Contexto Inicial (UML parcial + Questão 1, ~3 pts):**
  - 2 classes já existentes (`ClasseA` 1 -> * `ClasseB`) usando `LocalDateTime` / `LocalDate`.
  - Pede para implementar 1 método de validação/registro (ex: `registrarEntrada()` lançando `IllegalStateException` se houver algo em aberto).
- **Parte 2 — Novo Sistema (texto corrido, sem tópicos):**
  - **Regra 1 (Interface / Strategy):** Um papel/comportamento que a pessoa/objeto pode **trocar dinamicamente** (`«interface»`, `mudarPerfil(...)`).
  - **Regra 2 (Classe + Enum):** Um objeto de controle com regra de validação que varia apenas por **valor/prazo** (`«enum»` com atributo `private final` e método de validação).
  - **Regra 3 (Gerenciadora + Streams):** Uma classe central com `Map<Integer, T>` (ou `List<T>`) e `List<Registro>`, gerando **relatórios filtrados** (`Predicate<T>`) e **média/soma** (`Stream`).
- **Questão 2 (10 pts):** Diagrama de Classes UML completo (sem construtores nem get/set).
- **Questão 3 (a, b, c — 4 pts cada):**
  - **a)** Método da classe que implementa a interface (validando estado/regra e lançando `IllegalStateException`).
  - **b)** Método de relatório com `Predicate<T>` + `Stream` + os 2 predicados do usuário.
  - **c)** Método de cálculo (`average()` ou `sum()`) com `Stream` + filtro.

---

## 2. Moldes de Código para Memorizar

### Molde 1 — Relatório com `Predicate<T>` e `Stream` (3b)
```java
public String relatorio(Predicate<Classe> cond) {
    return mapa.values().stream() // se for List, usar: lista.stream()
        .filter(cond)
        .map(x -> x.toString())
        .reduce((a, b) -> a + "\n" + b)
        .orElse("Nenhum registro encontrado");
}
// Predicados:
Predicate<Classe> p1 = x -> x.metodoBooleano(param);
Predicate<Classe> p2 = x -> x.quant() > valorN;
```

### Molde 2 — Média ou Soma com `Stream` (3c)
```java
public double media() {
    return registros.stream()
        .filter(r -> r.tempo() > 0)
        .mapToDouble(r -> r.tempo())
        .average() // ou .sum() para soma
        .orElse(0);
}
```

### Molde 3 — `Enum` com Prazo/Valor e Validação de Data
```java
enum EValidade {
    FIXO(30), FLEX(1);
    private final int prazo;
    private EValidade(int prazo) { this.prazo = prazo; }
    public boolean valido(LocalDate data) {
        return LocalDate.now().isBefore(data.plusDays(this.prazo));
    }
}
```

### Molde 4 — `Interface` (Troca de Papel)
```java
interface IVisitante {
    Visita registrarVisita();
}
// Na classe dona:
private IVisitante perfil;
public boolean mudarPerfil(IVisitante novo) {
    if (novo == null) return false;
    this.perfil = novo;
    return true;
}
```
