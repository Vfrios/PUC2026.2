package exercicios;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/*
 * ============================================================================
 * EXERCÍCIO 07 — Comparable + Comparator (Nível Difícil)
 * ============================================================================
 * Enunciado:
 * 1. Crie a classe Pedido que implementa Comparable<Pedido>:
 *    - Atributos privados: numero (int), cliente (String), valorTotal (double).
 *    - Construtor recebendo numero, cliente e valorTotal:
 *        * numero <= 0, cliente nulo/vazio ou valorTotal <= 0 -> IllegalArgumentException.
 *    - Getters: getNumero(), getCliente(), getValorTotal().
 *    - compareTo(Pedido outro): ordem natural por NUMERO crescente (Integer.compare).
 *    - toString(): retorne "#" + numero + " - " + cliente + " (R$ " + valorTotal + ")".
 * 2. No main de Ex07:
 *    - Crie uma List<Pedido> com 3 pedidos fora de ordem.
 *    - Ordene pela ordem natural (Collections.sort) e imprima.
 *    - Depois, ordene por VALOR DECRESCENTE usando Comparator:
 *      lista.sort(Comparator.comparingDouble(Pedido::getValorTotal).reversed());
 *      e imprima novamente.
 * ============================================================================
 */

public class Ex07 {
    public static void main(String[] args) {
        List<Pedido> p = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            int num = Integer.parseInt(IO.readln("Digite numero"));
            String cliente = IO.readln("Nome do cliente: ");
            double preco = Double.parseDouble(IO.readln("Digite preco"));

            p.add(new Pedido(num, cliente, preco));

        }
        Collections.sort(p);
        for (Pedido pedido : p) {
            IO.println(pedido);
        }
        p.sort(Comparator.comparingDouble(Pedido::valor).reversed());

        for (Pedido pedido : p) {
            IO.println(pedido);
        }
    }
}


class Pedido implements Comparable<Pedido> {
    private int numero;
    private String cliente;
    private double valor;

    public Pedido(int num, String cli, double val) {
        if (num <= 0)
            new IllegalArgumentException("Numero invalido");
        if (cli == null || cli.isBlank())
            throw new IllegalArgumentException("Clente invalido");

        if (val <= 0)
            throw new IllegalArgumentException("Valor invalido");

        numero = num;
        cliente = cli;
        valor = val;

    }
    
    @Override 
    public int compareTo(Pedido outro) {
        return Integer.compare(this.numero, outro.numero);
    }

    @Override 
    public String toString() {
        return "#" + numero + " - " + cliente + " (R$ " + valor + ")";
    }
}
