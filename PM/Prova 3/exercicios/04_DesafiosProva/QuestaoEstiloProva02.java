package exercicios;

import java.util.ArrayList;
import java.util.List;

/*
 * ============================================================================
 * QUESTÃO ESTILO PROVA 02 — Nível Médio (Texto Corrido + UML Base)
 * ============================================================================
 * Enunciado:
 *
 * "Uma loja virtual precisa calcular o frete de seus pedidos. Todo pedido
 * possui um código numérico positivo, um valor de compra e uma modalidade de
 * entrega. Na entrega NORMAL, o frete custa R$ 15,00 fixos, mas fica grátis
 * se o valor da compra for maior ou igual a R$ 200,00. Na entrega EXPRESSA,
 * o frete custa 10% do valor da compra, com valor mínimo de R$ 20,00.
 *
 * O sistema deve permitir que o cliente altere a modalidade de entrega do
 * pedido antes de finalizá-lo. Códigos menores ou iguais a zero e valores de
 * compra menores ou iguais a zero devem ser rejeitados.
 *
 * Tarefa:
 * 1. Complete o UML base abaixo para atender aos novos requisitos:
 *
 *    +-------------------------------+
 *    | Pedido                        |
 *    +-------------------------------+
 *    | - codigo: int                 |
 *    | - valorCompra: double         |
 *    +-------------------------------+
 *    | + Pedido(codigo: int, valor: double) |
 *    | + valorFinal(): double        |
 *    +-------------------------------+
 *
 * 2. Modele e implemente a interface e as classes necessárias (OO e SOLID).
 * 3. No main, crie um Pedido de R$ 150,00 (Normal), imprima o valorFinal(),
 *    altere para Expressa e imprima o novo valorFinal()."
 * ============================================================================
 */

public class QuestaoEstiloProva02 {
    public static void main(String[] args) {
        /*try {
            int codigo = Integer.parseInt(IO.readln("Digite o codigo"));
            double valor = Double.parseDouble(IO.readln("Digite o valor da compra"));
        
            Pedido p = new Pedido(codigo, valor);
            IO.prinln(p.valorFinal());
        
        } catch (NumberFormatException e) {
            IO.println("Digite numero valido");
        } catch (IllegalArgumentException e) {
            IO.println("Erro" + e.getMessage);
        }*/
        Pedido p = Pedido(1234, 150.0);
        IO.println(p.valorFinal());
        p.alterarModo();
        IO.println(p.valorFinal());
        
    }
}


interface IModalidade {
    double calcularFrete();
}

class Normal implements IModalidade {
    private final static double FRETE = 15;
    double valorCompra;

    public Normal(double valorCompra) {
        if (valorCompra < 0)
            throw new IllegalArgumentException("Valor invalido");
        this.valorCompra = valorCompra;
    }

    @Override
    public double calcularFrete() {
        if (valorCompra >= 200)
            return 0.0;
        else
            return FRETE;
    }
}

class Express implements IModalidade {
    private final static double FRETE = 0.10;
    double valorCompra;

    public Express(double valorCompra) {
        if (valorCompra < 0)
            throw new IllegalArgumentException("Valor de compra inferior");
        this.valorCompra = valorCompra;
    }
    
    @Override 
    public double calcularFrete() {
        if (valorCompra < 20)
            throw new IllegalArgumentException("Valor de compra inferior");
        else
            return valorCompra * FRETE;
    }
}


class Pedido {
    private int codigo;
    private double valorCompra;
    private IModalidade modalidade = new Normal(valorCompra); 

    public Pedido(int codigo, double valorCompra) {
        if (codigo <= 0 || valorCompra <= 0)
            throw new IllegalArgumentException("Codigo invalido");
        this.codigo = codigo;
        this.valorCompra = valorCompra;

    }
    
    public void alterarModo() {
        modalidade = new Express(valorCompra);
    }

    public double valorFinal() {
        return valorCompra + modalidade.calcularFrete();
    }
}
