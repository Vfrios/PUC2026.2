package exercicios;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * ============================================================================
 * SIMULADO 01 — Prova 3 de Programação Modular (25 pontos | Meta: 30-50 min)
 * ============================================================================
 * CONTEXTO:
 * "Um hotel gerencia reservas de seus quartos. Todo quarto possui número
 * (positivo) e diária base (positiva), podendo ser QuartoSimples (sem taxa
 * extra) ou QuartoLuxo (possui hidromassagem: se tiver, soma R$ 80,00 na
 * diária). Além disso, o preço da diária varia conforme a temporada da reserva:
 * BAIXA (sem acréscimo), MEDIA (+20%) ou ALTA (+50%).
 *
 * Cada reserva possui um código (positivo), um quarto, a quantidade de diárias
 * (positiva), a temporada e uma política de cancelamento, sendo ordenável
 * naturalmente pelo código. Na política flexível, a multa de cancelamento é
 * 10% do valor total da reserva; na política rígida, a multa é 50% do valor
 * total, mas se a reserva tiver 5 ou mais diárias, a multa sobe para 70%.
 * O hóspede pode alterar a política de cancelamento antes do check-in.
 * O hotel mantém todas as reservas para buscar por código e calcular o
 * faturamento total."
 *
 * ----------------------------------------------------------------------------
 * QUESTÃO 1 (8 pts) — UML Completa (escreva aqui em comentário ou no papel):
 * Complete o UML base abaixo:
 *   Hotel (- nome, - reservas: List<Reserva>, + faturamentoTotal(): double)
 *   Reserva (- codigo: int, - diarias: int, + valorTotal(): double)
 *
 * QUESTÃO 2 (5 pts) — Enum + Abstract + Concrete:
 * Implemente ETemporada, Quarto (abstract) e QuartoLuxo (com validações).
 *
 * QUESTÃO 3 (5 pts) — Interface + Mudança de Estado + Comparable:
 * Implemente IPoliticaCancelamento, CancelamentoFlexivel, CancelamentoRigido
 * e a classe Reserva (com mudarPolitica, valorCancelamento e compareTo).
 *
 * QUESTÃO 4 (4 pts) — Métodos em Hotel:
 * Implemente buscarReserva(int codigo) (lança IllegalArgumentException se não
 * achar) e faturamentoTotal().
 *
 * QUESTÃO 5 (3 pts) — main com try/catch:
 * No main de Simulado01, leia código, número do quarto e diárias com IO.readln,
 * crie um QuartoLuxo e uma Reserva, e trate NumberFormatException e
 * IllegalArgumentException.
 * ============================================================================
 */

public class Simulado01 {
    public static void main(String[] args) {
        try{
            String codigo = IO.readln("Digite o codigo");
            int numero = Integer.parseInt(IO.readln("Digite o numero do quarto"));
            int diarias = Integer.parseInt(IO.readln("Digite a quantidade de diarias"));
            
        } catch (IllegalNumberFormatException e){
            IO.println("Numeros inseridos incorretos");
        } catch (IllegalArgumentException e) {
            IO.println("ERRO"+ e.getMessage());
        }


    }
}


enum ETemporada {
    BAIXA(0.0), MEDIA(0.2), ALTA(0.5);

    private final double acrescimo;

    private ETemporada(double acrescimo) {
        this.acrescimo = acrescimo;
    }

    public double getAcrescimo() {
        return acrescimo;
   }
}

abstract class Quarto {
    private int numero;
    private int diariaBase;

    public abstract double diariaFinal();
    public int getDiariaBase(){
        return diariaBase;
    }
}


class QuartoSimples extends Quarto {
    @Override
    public double diariaFinal() {
        return getDiariaBase();
    }

}

class QuartoLuxo extends Quarto {
    private final static double HIDRO = 80;
    private boolean temHidro;

    @Override
    public double diariaFinal() {
        if (temHidro = true) {
            return getDiariaBase() + HIDRO;
        } else
            return getDiariaBase();
    }
}


class Reserva implements Comparable<Reserva> {
    private int codigo;
    private int diarias;
    private Quarto quarto;
    private temporada ETemporada;
    private IPolitica politica;

    public Reserva(int codigo, int diarias) {
        if (codigo < 0 || diarias < 0)
            throw new IllegalArgumentException("Codigo e diaria deve serm positivo");
        this.codigo = codigo;
        this.diarias = diarias;
        this.politica = new PFlexivel();
    }

    public int getCodigo() {
        return codigo;
    }

    public void mudarPolitica(IPolitica politica) {
        return this.politica = new PRigida();
    }

    @Override 
    public compareTo(Reserva outra){
        return Int.compare(this.codigo,outra.codigo);
    }

    public double valorCancelamento() {
        return this.politica.calcularMulta(valorTotal(),this.diarias);
    }

    public double valorTotal() {
        return diarias * quarto.diariaFinal();
    }
}


interface IPolitica {
    public calcularMulta(double valorReserva, int diarias);
}

class PFlexivel implements IPolitica {
    private final static double MULTA = 0.10;

    public calcularMulta(double valorReserva, int diarias){
        return valorReserva*diarias*MULTA;
    }
}



class PFlexivel implements IPolitica {
    private final static double MULTA = 0.5;
    private final static double MULTA_LONGA = 0.70;

    public calcularMulta(double valorReserva, int diarias){
        if(diarias<7)        return valorReserva*diarias*MULTA;
        else return valorReserva*diarias*MULTA_LONGA; 
    }
}

class Hotal {
    private String nome;
    private List<Reservas> reserva = new ArreyList<>();

    pulblic Hotel(String nome) {
        if (nome == null || nome.isBlank)
            throw new IllegalArgumentException("Nome vazio ou invalido");
        this.nome = nome;
    }

    public Reserva buscarReserva(int codigo) {
        for (Reserva r : reserva) {
            if (r.getCodigo() == codigo)
                return r;
        }
        throw new IllegalArgumentException("Reserva nao identificada");
    }

    public double faturamentoTotal() {
        double soma = 0;
        for (Reserva r : reserva) {
            soma += r.valorTotal();
        }
        return roma;
    }
}
