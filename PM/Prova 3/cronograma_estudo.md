# Cronograma e Guia de Estudo — Prova 3 de Programação Modular

- **Prova:** Segunda-feira, 07/12 às 21h00
- **Meta:** Mínimo 20/25 (ideal 22/25)
- **Regra de ouro:** Faça pausas de 10 min a cada 90 min. Resolva tudo **no papel e sem consulta** (só vale como estudado o que você escreveu sem olhar).

---

## 1. Plano Diário (01/12 a 07/12)

| Dia e Horário | Bloco | Tema | Meta ("Pronto quando...") |
| :--- | :--- | :--- | :--- |
| **Ter 01/12**<br>15:30 – 22:30 *(7h)* | 15:30 – 17:30 | **Interfaces e Habilidades** (`PM_12`, `PM_13`) | Refazer o ES14 (Amplexa) no papel |
| | 17:30 – 19:00 | **Comparable e Comparator** | Ordenar `Produto` por nome e `Pedido` por valor |
| | 19:00 – 21:00 | **Mudança de Estado por Interface** (`PM_14`, Xulambs v7) | Refazer questão com `IContrato` / `IFidelidade` |
| | 21:00 – 22:30 | **SOLID (I e D) + UML com Interfaces** (`PM_15`) | Achar/corrigir 3 violações e desenhar UML completo do ES14 |
| **Qua 02/12**<br>09:00 – 22:30 *(~11h úteis)* | 09:00 – 11:30 | **Genéricos (`BaseDados<T>`)** (`PM_16`) | Escrever `BaseDados<T>` completa de memória |
| | 11:30 – 13:30 | **Coleções (`List`, `Set`, `Map`)** | Buscar, remover (`removeIf`) e contar sem erro |
| | 14:30 – 16:30 | **Lambda e Interfaces Funcionais** | Escrever 5 lambdas (`Predicate`, `Function`, `Comparator`) |
| | 16:30 – 19:00 | **Streams** | Resolver 8 exercícios de stream em 1 linha cada |
| | 19:00 – 20:30 | **Optional** | Reescrever 2 buscas que retornavam `null` |
| | 20:30 – 22:30 | **JUnit (`assertThrows` e `assertEquals` com delta)** | Testar 2 métodos (caminho feliz, borda e exceção) |
| **Qui 03/12**<br>09:00 – 12:00 *(3h)* | 09:00 – 10:00 | **Reforço P2: Enum** (`PM_6`) | Escrever um `enum` com atributo, construtor e método |
| | 10:00 – 11:15 | **Reforço P2: Abstract x Concreta e Herança** (`PM_7`, `PM_9`) | Escrever `Imovel` abstrata com 2 filhas |
| | 11:15 – 12:00 | **Reforço P2: Exceções + Autoquiz** (`PM_11`) | Responder autoquiz sem erro |
| *(Tarde/Noite)* | — | *Livre (outra prova)* | — |
| **Sex 04/12**<br>09:00 – 22:30 *(~11h úteis)* | 09:00 – 12:00 | **Fechamento / Pendências + ES15 (Xulambs Parking)** | Resolver o ES15 completo (melhor prévia da P3) |
| | 13:30 – 16:00 | **Simulado 1 (Cronometrado - 2h30)** | Prova completa de 5 blocos no papel |
| | 16:00 – 19:00 | **Correção rigorosa + Tabela de Erros** | Anotar cada erro e refazer as questões erradas |
| | 19:30 – 22:30 | **Mini-simulado focado** | Genéricos, Stream, Optional, Enum e Abstract sem consulta |
| **Sáb 05/12**<br>09:00 – 12:00<br>14:00 – 18:00 *(7h)* | 09:00 – 12:00 | **Simulado 2 (Cronometrado - 2h30) + Início Correção** | Prova completa no papel |
| | 14:00 – 18:00 | **Correção do Simulado 2 + Reforço nos pontos fracos** | Refazer do zero tudo que errou no Simulado 2 |
| **Dom 06/12**<br>09:00 – 12:00<br>14:00 – 18:00 *(7h)* | 09:00 – 12:00 | **Simulado 3 (Cronometrado - 2h30) + Correção** | Bater **20+ / 25** (meta ideal 22/25) |
| | 14:00 – 18:00 | **Reforço direcionado pela Tabela de Erros** | Zerar os erros recorrentes |
| **Seg 07/12**<br>09:00 – 20:00 *(Prova às 21h)* | 09:00 – 12:00 | **Simulado 4 (Completo: UML, Enum, Main, P3, Abstract, JUnit)** | Fazer no papel em 2h30 e corrigir |
| | 13:30 – 17:00 | **Simulado 5 (Completo) + Correção rápida** | Foco em velocidade, robustez e sintaxe limpa |
| | 17:00 – 20:00 | **Revisão final da Tabela de Erros e Checklist** | Descansar às 20h, comer bem; prova às 21h |

---

## 2. Conteúdo Completo que Será Estudado

### 2.1 Interfaces e Habilidades (`PM_12`, `PM_13`)
- Interface é um contrato (assinaturas + métodos `default`, `static` ou `private`).
- Uma classe pode implementar várias interfaces (`implements A, B`).
- Use interface para habilidades em hierarquias diferentes, múltiplas habilidades na mesma classe ou regra trocável em tempo de execução.
- **UML:** estereótipo `«interface»`, seta tracejada com ponta vazada (`..|>`) para quem implementa, seta cheia (`--|>`) para herança, losango para composição/agregação.

### 2.2 `Comparable` e `Comparator` (`PM_12`)
- `Comparable<T>`: ordem natural da própria classe (`compareTo(T outro)` retorna `< 0`, `0`, `> 0`).
- `Comparator<T>`: ordem alternativa/avulsa (`Comparator.comparing(...)`, `Comparator.comparingDouble(...)`).
- Uso: `Collections.sort(lista)` ou `lista.sort(comparator)`.

### 2.3 Mudança de Estado por Interface e Composição (`PM_14`, Xulambs v7)
- Isolar a regra que muda (ex.: `IFidelidade`, `IContrato`) em uma interface e injetar/compor no objeto (`Cliente` tem `IFidelidade`).
- Vantagens sobre herança: troca de comportamento em tempo de execução, sem `cast` entre irmãos, sem clonar atributos/listas, baixo acoplamento.
- Princípios envolvidos: **SRP**, **OCP** e **DIP**.

### 2.4 SOLID — I e D (`PM_15`)
- **ISP (Segregação de Interfaces):** nenhuma classe deve depender de métodos que não usa. Divida interfaces gordas em interfaces menores e coesas.
- **DIP (Inversão de Dependência):** módulos de alto e baixo nível dependem de abstrações (interfaces), não de classes concretas.
- **Revisão S, O, L:** Single Responsibility, Open/Closed, Liskov Substitution.

### 2.5 Genéricos — `BaseDados<T>` (`PM_16`)
- Classe genérica guarda qualquer tipo `T` (`class BaseDados<T>` ou `class BaseDados<T extends Comparable<T>>`).
- Métodos clássicos: `adicionar(T)`, `localizar(T)` (depende de `equals`), `remover(T)`, `filtrar(Predicate<T>)`.

### 2.6 Coleções (`List`, `Set`, `Map`)
- `List` (`ArrayList`, `LinkedList`): ordenada, aceita repetidos.
- `Set` (`HashSet`): sem repetidos, depende de `equals` e `hashCode`.
- `Map` (`HashMap`): pares chave-valor (`put`, `get`, `containsKey`, `getOrDefault`, `values`, `keySet`, `entrySet`).
- Nunca remover dentro de `for-each` (lança `ConcurrentModificationException`); use `removeIf(...)`.
- Encapsulamento: ao retornar coleção interna, devolva cópia ou lista imutável (`List.copyOf(...)`).

### 2.7 Lambda e Interfaces Funcionais
- `Predicate<T>`: `boolean test(T)` (filtrar/testar)
- `Function<T, R>`: `R apply(T)` (transformar/mapear)
- `Consumer<T>`: `void accept(T)` (executar ação)
- `Supplier<T>`: `T get()` (produzir valor)
- `Comparator<T>`: `int compare(T, T)` (ordenar)

### 2.8 Streams e `Optional`
- **Stream:** `fonte.stream()` -> operações intermediárias (`filter`, `map`, `mapToDouble`, `sorted`, `distinct`, `limit`) -> operação terminal (`sum`, `count`, `average`, `toList`, `max`, `min`, `findFirst`, `anyMatch`, `forEach`).
- **`Optional<T>`:** evita retorno `null`. Métodos principais: `Optional.of(x)`, `Optional.ofNullable(x)`, `Optional.empty()`, `orElse(...)`, `orElseThrow(...)`, `ifPresent(...)`.

### 2.9 Exceções e JUnit (`PM_11`)
- JUnit 5: `@Test`, `assertEquals(esperado, atual, delta)` para `double`, `assertThrows(Excecao.class, () -> ...)`.
- Cobrir sempre: caminho feliz, caso de borda e caso de exceção.

### 2.10 Reforço da Prova 2 (`PM_6`, `PM_7`, `PM_8`, `PM_9`)
- **Enum:** conjunto fixo de constantes, construtor sempre `private`, pode ter atributos e métodos, `values()`, `valueOf("...")` (lança `IllegalArgumentException` se não existir).
- **Classe Abstrata x Concreta:** abstrata não pode ser instanciada; método abstrato não tem corpo e obriga implementação nas filhas concretas; `super(...)` na primeira linha do construtor da filha.
- **Polimorfismo de Inclusão e `Object`:** variável do tipo da mãe/interface recebe qualquer filha; `equals`, `hashCode` e `toString`.

---

## 3. Checklist de Robustez (Padrão da Prova)

- Parâmetro nulo ou fora da faixa → `IllegalArgumentException`
- Operação proibida no estado atual do objeto → `IllegalStateException`
- No programa principal (`main`): ler, converter e tratar `NumberFormatException`, e tratar retorno `null` ou `Optional` vazio de uma busca.
- Interação com o usuário (`Scanner`, `System.out`) fica no programa principal, **nunca** na classe de domínio.
- Regra que depende de constantes vai na classe que a possui; evite repetir lógica nas filhas.

---

## 4. Rubrica de Correção (Meta: 20+ / 25)

| Critério | Peso | O que é avaliado |
| :--- | :---: | :--- |
| Lógica correta e completa | 40% | Resolve o requisito inteiro, sem pseudocódigo nem reticências |
| Robustez | 20% | Valida parâmetros, estado e `null`, com a exceção certa |
| Projeto (OO e SOLID) | 20% | Interface ou abstração onde cabe, regra na classe dona, sem acoplar à classe concreta |
| Encapsulamento e estilo | 10% | Atributos privados, nomes claros, sem leitura/impressão em classe de domínio |
| Sintaxe Java | 10% | Compila no papel: tipos, ponto e vírgula, generics |

---

## 5. Tabela de Erros Acumulada

| Data | Exercício | Erro | Critério Perdido | Regra para não repetir | Refeito? |
| :--- | :--- | :--- | :--- | :--- | :--- |
| | | | | | |
