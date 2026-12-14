import java.util.ArrayList;
import java.util.List;

/*
 * ============================================================================
 * EXERCÍCIO 10 — Mudança de Estado + Lista (Nível Médio/Difícil - Estilo Prova)
 * ============================================================================
 * Enunciado:
 * Uma empresa de entregas calcula o frete de acordo com o nível do entregador.
 * 1. Crie a interface INivelEntrega com o método:
 *    - double calcularBonus(double valorBase);
 * 2. Crie duas classes que implementam INivelEntrega:
 *    - NivelIniciante: retorna 0.0.
 *    - NivelVeterano: retorna 25% do valorBase (valorBase * 0.25).
 * 3. Crie a classe Entregador:
 *    - Atributos privados: nome (String), entregas (List<Double>), nivel (INivelEntrega).
 *    - Construtor recebendo nome (valide nulo/vazio -> IllegalArgumentException),
 *      inicia entregas = new ArrayList<>() e nivel = new NivelIniciante().
 *    - Método void registrarEntrega(double valorBase):
 *        * Se valorBase <= 0 -> IllegalArgumentException("Valor invalido")
 *        * Calcula valorFinal = valorBase + nivel.calcularBonus(valorBase)
 *        * Adiciona valorFinal na lista entregas
 *        * Se entregas.size() >= 3 -> troca nivel = new NivelVeterano() automaticamente!
 *    - Método double totalRecebido():
 *        * Percorre entregas com for-each e retorna a soma total.
 * 4. No main de Ex10:
 *    - Crie um Entregador, registre 4 entregas de R$ 100.0 cada
 *      (as 3 primeiras como Iniciante, a 4ª já como Veterano) e imprima totalRecebido().
 * ============================================================================
 */

public class Ex10 {
    public static void main(String[] args) {
        Entregador e1 = new Entregador("V");

        e1.registrarEntrega(100.0);
        e1.registrarEntrega(100.0);
        e1.registrarEntrega(100.0);
        e1.registrarEntrega(100.0);

        IO.println(e1);
    }
}


interface INivelEntrega {
    public double calcularBonus(double valorBase);
}


class NivelIniciante implements INivelEntrega {
    @Override 
    public double calcularBonus(double valorBase) {
        return 0.0;
    }
}


class NivelVeterano implements INivelEntrega {
    private final static double BONUS = 0.25;
    @Override 
    public double calcularBonus(double valorBase) {
        return valorBase * BONUS;
    }
}


class Entregador {
    private String nome;
    private INivelEntrega nivel;
    private List<Double> entregas;

    public Entregador(String nome) {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("Nome invalido");
        this.nome = nome;
        nivel = new NivelIniciante();
        entregas = new ArrayList<>();

    }

    public void registrarEntrega(double valorBase) {
        double valorFinal;
        if (valorBase <= 0)
            throw new IllegalArgumentException("Valor invalido");
        valorFinal = valorBase + nivel.calcularBonus(valorBase);
        entregas.add(valorFinal);
        if(entregas.size()>=3)
            nivel = new NivelVeterano();
    }

    public double totalRecebido() {
        double valorTotal=0;
        for (Double e : entregas) {
            valorTotal += e;
        }
        return valorTotal;
    }
    public String toString() {
        return "TOTAL" + totalRecebido();
    }
}

/*
 *    - Método void registrarEntrega(double valorBase):
 *        * Se valorBase <= 0 -> IllegalArgumentException("Valor invalido")
 *        * Calcula valorFinal = valorBase + nivel.calcularBonus(valorBase)
 *        * Adiciona valorFinal na lista entregas
 *        * Se entregas.size() >= 3 -> troca nivel = new NivelVeterano() automaticamente!
*/
