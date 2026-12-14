
## Parte 1 — Contexto Inicial

Ao longo da disciplina, iniciamos o sistema de controle de acesso de um clube recreativo com as classes **Frequentador** e **Visita**. Cada frequentador possui nome, documento e uma lista de suas visitas (`LinkedList<Visita>`). Cada visita registra a data e hora de entrada (`LocalDateTime`) e de saída (`LocalDateTime`), sendo capaz de informar o tempo de permanência em minutos (`tempo()`) e se ocorreu em uma determinada data. Ao registrar uma entrada, o frequentador deve garantir que não haja nenhuma visita anterior ainda em aberto (com `tempo() == 0`), lançando `IllegalStateException` caso contrário, e retornar a quantidade total de visitas registradas. O modelo parcial destas classes pode ser visto abaixo:

```text
+------------------------------------------+      +------------------------------------------+
|               Frequentador               |      |                  Visita                  |
+------------------------------------------+      +------------------------------------------+
| - nome: String                           | 1  * | - entrada: LocalDateTime                 |
| - documento: String                      |----->| - saida: LocalDateTime                   |
| - visitas: List<Visita>                  |      +------------------------------------------+
+------------------------------------------+      | + registrarSaida(): int                  |
| + registrarEntrada(): int                |      | + tempo(): int                           |
| + registrarSaida(): int                  |      | + ehNaData(data: LocalDate): boolean     |
| + visitouNoDia(data: LocalDate): boolean |      +------------------------------------------+
| + historico(): String                    |
+------------------------------------------+
```

**1)** Escreva o código para o método `registrarEntrada()` na classe `Frequentador`, obedecendo ao projeto da classe e às regras de validação. Você pode considerar que o restante da classe já está implementado. **(3 pontos)**

---

## Parte 2 — Novo Sistema: "Clube"

Com as classes iniciais implementadas, o clube precisa expandir seu sistema com duas novas regras: primeiro, a diferenciação da entrada de **sócios** e **convidados**. Como uma pessoa pode trocar entre estes papéis (por exemplo, ao adquirir uma cota ou se desassociar), deve ser possível alterar o perfil de visitante dinamicamente. Um **sócio** tem direito a emitir até **2 convites** por mês para um convidado. A segunda regra é a existência do **convite**: um **convidado** só pode registrar sua visita se possuir um convite não utilizado e dentro do prazo de validade, que varia conforme o tipo de validade (**FIXO** de 30 dias ou **FLEX** de 1 dia a partir da data de emissão). Além disso, o **Clube** gerencia seus frequentadores (indexados pelo documento) e todas as visitas realizadas, devendo gerar relatórios de frequentadores filtrados por condições escolhidas pelo usuário (como frequentadores que visitaram em uma **data específica** ou que possuem mais de **N visitas**) e calcular a **média de tempo de visitação** (considerando apenas visitas já finalizadas).

**2)** Utilizando todos os conceitos vistos até hoje na disciplina, **modele um diagrama de classes UML completo** para o problema proposto. Seu diagrama pode usar as classes `Frequentador` e `Visita` já existentes. O modelo deve incluir **classes, interfaces, enums, relacionamentos, atributos e métodos** necessários para resolver completamente o problema. **Não é necessário incluir construtores ou métodos get/set.** *(Obs: a classe Clube não é obrigatória nesta resposta, caso suponha métodos do app).* **(10 pontos)**

**3)** Considerando seu modelo em (2), escreva os códigos responsáveis por: **(4 pontos cada)**
- **a)** *Registrar a visita* de um **convidado**, validando se ele possui convite disponível e se o convite é válido e ainda não foi usado (lançando `IllegalStateException` caso contrário).
- **b)** *Gerar o relatório de frequentadores* no **Clube** utilizando `Predicate<Frequentador>` e `Stream`, além de escrever os dois predicados para: (i) frequentadores que visitaram em uma **data escolhida** pelo usuário e (ii) frequentadores com mais de **N visitas**.
- **c)** *Calcular a média de visitação* no **Clube** utilizando `Stream`, considerando apenas visitas com `tempo() > 0`.

---

### Documentação de apoio (Java)

**Streams e Predicados:**
- `Collection.stream()`: retorna um fluxo de elementos.
- `filter(Predicate<T>)`, `map(Function<T, R>)`, `mapToDouble(ToDoubleFunction<T>)`.
- `reduce(BinaryOperator<T>)`, `average()`, `orElse(T outro)`.
- `LocalDate.now().isBefore(data.plusDays(prazo))`: verifica se a data atual está dentro do prazo.

**Lista de exceções comuns em Java:**
- `IllegalArgumentException` – parâmetro inválido foi passado para um método.
- `IllegalStateException` – tentativa de executar uma operação não permitida para o estado atual do objeto.
