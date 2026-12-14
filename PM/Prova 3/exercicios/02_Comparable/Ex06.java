import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * ============================================================================
 * EXERCÍCIO 06 — Comparable (Nível Básico)
 * ============================================================================
 * Enunciado:
 * 1. Crie a classe Produto que implementa Comparable<Produto>:
 *    - Atributos privados: nome (String) e preco (double).
 *    - Construtor recebendo nome e preco (valide: nome nulo/vazio ou preco <= 0
 *      lançam IllegalArgumentException).
 *    - Getters: getNome() e getPreco().
 *    - Implemente compareTo(Produto outro) para ordenar por PREÇO crescente
 *      (use Double.compare(this.preco, outro.preco)).
 *    - Sobrescreva toString() retornando nome + " - R$ " + preco.
 * 2. No main de Ex06:
 *    - Crie uma List<Produto>, adicione 3 produtos fora de ordem,
 *      ordene com Collections.sort(lista) e imprima a lista.
 * ============================================================================
 */

public class Ex06 {
    public static void main(String[] args) {
        List<Produto> p = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            String nome = IO.readln("Nome: ");
            double valor = Double.parseDouble(IO.readln("Valor: "));
            p.add(new Produto(nome, valor));
        }
        Collections.sort(p);
        for (Produto produto : p) {
            IO.println(produto);
        }
    }
}


class Produto implements Comparable<Produto> {
    
    private String nome;
    private double preco;

    public Produto(String n, double preco) {
        if (n == null || n.isBlank())
            throw new IllegalArgumentException("Nome invalido");
        if (preco <= 0)
            throw new IllegalArgumentException("Numero invalido");
        nome = n;
        this.preco = preco;
    }

    //get e set nao irei fazer pq ele nunca pede

    @Override 
    public int compareTo(Produto outro) {
        return Double.compare(this.preco, outro.preco);
    }

    @Override 
    public String toString() {
        return nome + " - R$ " + preco;
    }
}
