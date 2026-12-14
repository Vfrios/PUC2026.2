package exercicios;

public class Ex01 {
    ITributavel p = new Produto("Teclado", 100.0);
    IO.println(p.calcularImposto);
}



public interface ITributavel {
    double calcularImposto();
}

public class Produto implements ITributavel {
    private String name;
    private double preco;

    Produto(String n, double p) {
        if (preco <= 0)
            throw IllegalArgumentException("Preco deve ser acima de 0");
        if (name.isEmpty() || name == null)
            throw IllegalArgumentException("Nome precisa ser preenchido");
        name = n;
        preco = p;
    }

    public calcularImposto(){
        private final static double DESCONTO = 10;
        return preco*(1-DESCONTO);
    }
}




/*
 * ============================================================================
 * CORREÇÃO E OBSERVAÇÕES (Exercício 01)
 * ============================================================================
 * | Linha | O que aconteceu                              | Como corrigir (Regra de Prova)                                              |
 * |-------|----------------------------------------------|-----------------------------------------------------------------------------|
 * | 12-17 | Validou atributos antes de atribuir n e p    | Sempre valide os parâmetros (p <= 0 e n == null || n.isBlank()), nessa ordem|
 * | 13,15 | throw IllegalArgumentException(...)          | Faltou o new: throw new IllegalArgumentException(...)                       |
 * | 20    | public calcularImposto()                     | Faltou o tipo de retorno (double) e o @Override                             |
 * | 21-22 | private static final dentro do método        | Constante fica na classe (fora do método). 10% = 0.10; imposto = preco*0.10 |
 * | 28-29 | Código solto na classe e falta de ()         | Coloque dentro de main e chame p.calcularImposto()                          |
 * ============================================================================
 * Nota estimada: 5,5 / 10
 */
