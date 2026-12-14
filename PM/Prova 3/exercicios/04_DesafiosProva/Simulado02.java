package exercicios;

import java.util.ArrayList;
import java.util.List;

/*
 * ============================================================================
 * SIMULADO 02 — Prova 3 de Programação Modular (25 pontos | Meta: 30-50 min)
 * ============================================================================
 * CONTEXTO:
 * "Uma transportadora gerencia entregas de pacotes. Todo pacote possui código
 * (positivo) e peso em kg (positivo), podendo ser PacoteComum (custo base de
 * R$ 10,00 por kg) ou PacoteFragil (custo base de R$ 15,00 por kg, e se
 * precisar de seguro especial, soma R$ 50,00 fixos).
 *
 * Cada entrega possui um número de rastreio (positivo), um pacote, a distância
 * em km (positiva), uma prioridade de envio — NORMAL (sem acréscimo),
 * RAPIDA (+25% sobre o valor) ou URGENTE (+60% sobre o valor) — e uma tabela
 * de tarifa, sendo ordenável naturalmente pelo número de rastreio.
 * Na tarifa padrão, o valor adicional de distância é R$ 0,50 por km; na tarifa
 * corporativa, é R$ 0,30 por km, mas se a distância passar de 500 km, concede
 * 10% de desconto no valor final. O cliente pode alterar a tabela de tarifa
 * antes da postagem. A transportadora mantém todas as entregas para buscar por
 * rastreio e calcular a receita total."
 *
 * ----------------------------------------------------------------------------
 * QUESTÃO 1 (8 pts) — UML Completa (no papel ou em comentário):
 * Complete o UML base:
 *   Transportadora (- nome, - entregas: List<Entrega>, + receitaTotal(): double)
 *   Entrega (- rastreio: int, - distanciaKm: double, + valorFinal(): double)
 *
 * QUESTÃO 2 (5 pts) — Enum + Abstract + Concrete:
 * Implemente EPrioridade, Pacote (abstract) e PacoteFragil (com construtores e
 * validações).
 *
 * QUESTÃO 3 (5 pts) — Interface + Mudança de Estado + Comparable:
 * Implemente ITarifaFrete, TarifaPadrao, TarifaCorporativa e a classe Entrega
 * (com mudarTarifa, valorFinal e compareTo).
 *
 * QUESTÃO 4 (4 pts) — Métodos em Transportadora:
 * Implemente buscarEntrega(int rastreio) (lança IllegalArgumentException se
 * não achar) e receitaTotal().
 *
 * QUESTÃO 5 (3 pts) — main com try/catch:
 * Leia rastreio, código do pacote, peso e distância com IO.readln, crie um
 * PacoteFragil e uma Entrega, e trate NumberFormatException e
 * IllegalArgumentException.
 * ============================================================================
 */

public class Simulado02 {
    public static void main(String[] args) {
        try{
            int rastreio = Integer.parseInt(IO.readln("DIGITe o rastreio"));
            int codigo = Interger.parseInt(IO.readln("Digite o codigo"));
            double pesoKG = Double.parseDouble(IO.readln("Digite o peso"));
            double distancia = Double.parseDouble(IO.readln("Digite a distancia"));
            boolean seguro = Boolean.parseBoolean(IO.readln("SEGURO? TRUE/FALSE"));
            PacoteFragil p = new Pacote(codigo,pesoKG,seguro);
            Entrega e = new Entrega(rastreio,distancia,p,EPrioridade.NORMAL);
        } catch (NumberFormatException e) {
            IO.println("Numero invalido");
        } catch (IllegalArgumentException e) {
            IO.println("ERRO: " + e.getMessage());
        }
    }
}    


class Transportadora {
    private String nome;
    private List<Entrega> entregas = new ArrayList<>();

    public Transportadora(String nome) {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException();
        this.nome = nome;
    }

    public Entrega buscEntrega(int rastreio) {
        for (Entrega entrega : entregas) {
            if (entrega.getRastreio() == rastreio)
                return enrtrega;
        }
        throw new IllegalArgumentException("Entrega nao encontrada");
    }

    public double receitaTotal() {
        double soma = 0;
        for (Entrega entrega : entregas) {
            soma += entrega.valorFinal();
        }
        return soma;
    }
}

class Entrega implements Comparable<Entrega> {
    private int rastreio;
    private double distanciaKm;
    private Pacote pacote;
    private EPriodidade prioridade;
    private ITarifa tarifa;

    public Entrega(int rastreio, double distanciaKm, Pacote pacote,EPriodidade prioridade ) {
        if (rastreio <= 0 || distanciaKm <= 0 || pacote==null||prioridade==null)
            throw new IllegalArgumentException("Rastreio e distancias devem ser positivos");
        this.rastreio = rastreio;
        this.distanciaKm = distanciaKm;
        this.tarifa = new TPadrao();
    }

    public int getRastreio() {
        return rastreio;
    }
    public void mudarTarifa(ITarifa tarifa) {
        if (tarifa == null)
            throw new IllegalArgumentException("Tarifa invalida");
        this.tarifa = tarifa;
    }

    public int compareTo(Entrega outra) {
        //desconsidere eu tive que consultar
        return Integer.compare(this.rastreio, outra.rastreio);
    }

    public double valorFinal() {
        return pacote.calcularCustoBase() * (1+prioridade.getFrete())+ 
                tarifa.calcularTarifa(distanciaKm, pacote.calcularCustoBase());
    }

}




interface ITarifa {
    public double calcularTarifa(double distanciaKm, double valorPacote);
}

class TPadrao implements ITarifa {
    private final static double ADICIONAL = 0.50;

    public double calcularTarifa(double distanciaKm, double valorPacote) {
        return distanciaKm * ADICIONAL;
    }

}

class TCorporativa implements ITarifa {

    private final static double ADICIONAL = 0.50;
    private final static double LIMITEKM = 500;
    private final static double DESCONTO = 0.10;

    public double calcularTarifa(double distanciaKm, double valorPacote) {
        if(distanciaKm<500) return distanciaKm * ADICIONAL;
        else return valorPacote*DESCONTO;
    }

}



abstract class Pacote {
    private int codigo;
    private double pesoKG;

    public Pacote(int codigo, double pesoKG) {
        if (codigo <= 0 || pesoKG <= 0)
            throw new IllegalArgumentExcepetion("Codigo e peso invalidos");
        this.codigo = codigo;
        this.pesoKG = pesoKG;
    }

    public double getPeso() {
        return pesoKG;
    }
    public abstract double calcularCustoBase();

}


class PacoteComum extends Pacote {
    private final static double CUSTO = 10.00;

    public PacoteComum(int codigo, double pesoKG) {
        super(codigo, pesoKG);
    }

    @Override 
    public double calcularCustoBase() {
        return getPeso() * CUSTO;
    }
}

class PacoteFragil extends Pacote {
    private final static double CUSTO = 15.00;
    private final static double FIXO = 50.00;
    private boolean seguro;

    public PacoteFragil(int codigo, double pesoKG, boolean seguro) {
        super(codigo, pesoKG);
        this.seguro = seguro;
    }
    
        
    @Override 
    public double calcularCustoBase() {
        if(seguro) return getPeso() * CUSTO + FIXO;
        else return getPeso() * CUSTO;
    }
}


enum EPriodiade {
    NORMAL(0.0), RAPIDA(0.25), URGENTE(0.60);

    private double frete;

    private EPrioridade(double frete){this.frete=frete;}

    private double getFrete() {
        return frete;}

}
