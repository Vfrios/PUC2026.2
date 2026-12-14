# Resumo Completo — Prova 3 de Programação Modular (Java 25)

## 1. Como identificar no texto da prova + UML (70% da prova)
- **"Pode mudar/alterar a qualquer momento":** `«interface»` (composição na classe dona + `mudar...(nova)`). Seta tracejada (`..|>`).
- **"Valores/taxas fixas por tipo/categoria":** `«enum»` (atributo `private final`, construtor `private` e `get...()`).
- **"Tipos que compartilham atributos, mas calculam diferente":** `«abstract»` + filhas com `extends` e `super(...)`. Seta cheia (`--|>`).
- **"Ordenável naturalmente por...":** `implements Comparable<Classe>` + `compareTo`.
- **UML:** Sempre coloque `-` (privado), `+` (público), parâmetros, retornos e multiplicidade (`1`, `*`).

## 2. Interface (Habilidades) & Mudança de Estado (Strategy)
```java
interface IPlano { double taxa(double v); }
class PlanoPadrao implements IPlano {
    @Override public double taxa(double v) { return 0.0; }
}
class Cliente {
    private IPlano plano = new PlanoPadrao();
    public void mudarPlano(IPlano novo) {
        if (novo == null) throw new IllegalArgumentException("Nulo");
        this.plano = novo;
    }
}
```

## 3. `Comparable<T>` e `Comparator`
```java
class Pedido implements Comparable<Pedido> {
    @Override public int compareTo(Pedido outro) {
        return Integer.compare(this.codigo, outro.codigo); // ou Double.compare
    }
}
Collections.sort(lista); // usa compareTo
lista.sort((a, b) -> Double.compare(b.valor(), a.valor())); // ordem alternativa
```

## 4. `Enum` com Valor
```java
enum EPorte {
    COMPACTO(0.0), LUXO(100.0);
    private final double acrescimo;
    private EPorte(double a) { this.acrescimo = a; }
    public double getAcrescimo() { return acrescimo; }
}
```

## 5. `Abstract` + `Concrete` (`extends` + `super`)
```java
abstract class Quarto {
    private int numero;
    public Quarto(int numero) {
        if (numero <= 0) throw new IllegalArgumentException("Invalido");
        this.numero = numero;
    }
    public abstract double diariaFinal();
}
class QuartoLuxo extends Quarto {
    public QuartoLuxo(int numero) { super(numero); } // 1ª linha!
    @Override public double diariaFinal() { return 200.0; }
}
```

## 6. Genéricos (`BaseDados<T>`) & Coleções (sem `Map`/`Stream`)
```java
class BaseDados<T extends Comparable<T>> {
    private List<T> dados = new ArrayList<>();
    public T localizar(T modelo) {
        for (T item : dados) if (item.equals(modelo)) return item;
        return null;
    }
    public List<T> listarOrdenado() {
        List<T> copia = new ArrayList<>(dados);
        Collections.sort(copia);
        return copia;
    }
}
```

## 7. Exceções e `main`
- **Parâmetro inválido:** `IllegalArgumentException` | **Estado inválido:** `IllegalStateException`
- **No `main`:** `try { ... } catch (NumberFormatException e) { ... } catch (IllegalArgumentException e) { ... }`
