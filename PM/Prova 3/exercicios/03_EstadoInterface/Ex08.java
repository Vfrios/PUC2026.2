import java.util.ArrayList;
import java.util.List;

/*
 * ============================================================================
 * EXERCÍCIO 08 — Mudança de Estado por Interface (Nível Básico/Médio - Xulambs)
 * ============================================================================
 * Enunciado:
 * Um sistema de pedidos tem descontos que mudam conforme a categoria do cliente.
 * 1. Crie a interface IFidelidade com o método:
 *    - double calcularDesconto(double valorPedido);
 * 2. Crie duas classes que implementam IFidelidade:
 *    - CategoriaPadrao: retorna 0.0 (sem desconto).
 *    - CategoriaVip: retorna 15% do valorPedido (valorPedido * 0.15).
 * 3. Crie a classe Cliente:
 *    - Atributos privados: nome (String), categoria (IFidelidade, inicia como new CategoriaPadrao()).
 *    - Construtor recebendo nome (valide nulo/vazio -> IllegalArgumentException).
 *    - Método void virarVip(): altera categoria = new CategoriaVip().
 *    - Método double pagarPedido(double valor):
 *        * Se valor <= 0 -> IllegalArgumentException("Valor invalido")
 *        * Calcula desconto = categoria.calcularDesconto(valor)
 *        * Retorna valor - desconto.
 * 4. No main de Ex08:
 *    - Crie um Cliente, imprima o valor de pagarPedido(100.0) como Padrão.
 *    - Chame virarVip() e imprima pagarPedido(100.0) como VIP.
 * ============================================================================
 */


public class Ex08 {
    public static void main(String[] args) {
        Cliente c = new Cliente("Vitor");
        IO.println("Padrao: R$ " + c.pagarPedido(100.0)); // 100.0

        c.virarVip();
        IO.println("VIP: R$ " + c.pagarPedido(100.0));    // 85.0
    }
}

interface IFidelidade {
    double calcularDesconto(double valorPedido);
}

class CategoriaPadrao implements IFidelidade {
    @Override
    public double calcularDesconto(double valorPedido) {
        return 0.0;
    }
}

class CategoriaVip implements IFidelidade {
    @Override
    public double calcularDesconto(double valorPedido) {
        return valorPedido * 0.15;
    }
}

class Cliente {
    private String nome;
    private IFidelidade categoria;

    public Cliente(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome invalido");
        }
        this.nome = nome;
        this.categoria = new CategoriaPadrao();
    }

    public void virarVip() {
        this.categoria = new CategoriaVip();
    }

    public double pagarPedido(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor invalido");
        }
        double desconto = this.categoria.calcularDesconto(valor);
        return valor - desconto;
    }
}
