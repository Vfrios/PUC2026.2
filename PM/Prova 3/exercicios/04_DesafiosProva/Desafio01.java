package exercicios;

import java.util.ArrayList;
import java.util.List;

/*
 * ============================================================================
 * DESAFIO 01 — Nível Prova 3 (Gabarito-Base Comentado)
 * ============================================================================
 * //ENUNCIADO - Item 1: UML Completo Atualizado
 *
 *  +----------------------------------+       +-------------------+
 *  | ClienteEstacionamento            |       | «enum»            |
 *  +----------------------------------+       | TipoVeiculo       |
 *  | - nome: String                   | ----> +-------------------+
 *  | - tipo: TipoVeiculo              |       | CARRO             |
 *  | - visitas: List<Double>          |       | MOTO              |
 *  | - plano: ICobranca               |       +-------------------+
 *  +----------------------------------+       | - tarifaBase: double|
 *  | + registrarVisita(horas: int): void      | + getTarifaBase() |
 *  | + mudarPlano(novo: ICobranca): void      +-------------------+
 *  | + totalPago(): double            |
 *  +----------------------------------+
 *                   | (usa / tem)
 *                   v
 *         +---------------------------------------------+
 *         | «interface» ICobranca                       |
 *         +---------------------------------------------+
 *         | + calcularValor(tarifaBase: double, horas: int): double |
 *         +---------------------------------------------+
 *                   ^                         ^
 *                   : (implements)            : (implements)
 *         +--------------------+    +--------------------+
 *         | PlanoHorista       |    | PlanoFidelidade    |
 *         +--------------------+    +--------------------+
 *         | + calcularValor()  |    | + calcularValor()  |
 *         +--------------------+    +--------------------+
 * ============================================================================
 */

public class Desafio01 {
    //ENUNCIADO - Item 3: main com try/catch tratando NumberFormatException e IllegalArgumentException
    public static void main(String[] args) {
        try {
            String nome = IO.readln("Nome do cliente: ");
            String tipoStr = IO.readln("Tipo (CARRO ou MOTO): ").toUpperCase();
            TipoVeiculo tipo = TipoVeiculo.valueOf(tipoStr);
            int horas = Integer.parseInt(IO.readln("Horas estacionado: "));

            ClienteEstacionamento cliente = new ClienteEstacionamento(nome, tipo);
            cliente.registrarVisita(horas);
            IO.println("Total pago: R$ " + cliente.totalPago());
        } catch (NumberFormatException e) {
            IO.println("Erro: digite um numero inteiro valido para as horas.");
        } catch (IllegalArgumentException e) {
            IO.println("Erro de validacao: " + e.getMessage());
        }
    }
}

//ENUNCIADO - Item 2a: Enum TipoVeiculo com tarifa base
enum TipoVeiculo {
    CARRO(10.0),
    MOTO(6.0);

    private final double tarifaBase;

    private TipoVeiculo(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }
}

//ENUNCIADO - Item 2b: Interface ICobranca
interface ICobranca {
    double calcularValor(double tarifaBase, int horas);
}

//ENUNCIADO - Item 2c: Planos implementando ICobranca
class PlanoHorista implements ICobranca {
    @Override
    public double calcularValor(double tarifaBase, int horas) {
        return tarifaBase * horas;
    }
}

class PlanoFidelidade implements ICobranca {
    private static final double DESCONTO = 0.20;

    @Override
    public double calcularValor(double tarifaBase, int horas) {
        double bruto = tarifaBase * horas;
        return bruto * (1.0 - DESCONTO);
    }
}

//ENUNCIADO - Item 2d: ClienteEstacionamento com mudança de estado e histórico
class ClienteEstacionamento {
    private String nome;
    private TipoVeiculo tipo;
    private List<Double> visitas;
    private ICobranca plano;

    public ClienteEstacionamento(String nome, TipoVeiculo tipo) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome invalido");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de veiculo invalido");
        }
        this.nome = nome;
        this.tipo = tipo;
        this.visitas = new ArrayList<>();
        this.plano = new PlanoHorista();
    }

    public void mudarPlano(ICobranca novoPlano) {
        if (novoPlano == null) {
            throw new IllegalArgumentException("Plano invalido");
        }
        this.plano = novoPlano;
    }

    public void registrarVisita(int horas) {
        if (horas <= 0) {
            throw new IllegalArgumentException("Horas devem ser maiores que zero");
        }
        double valor = this.plano.calcularValor(this.tipo.getTarifaBase(), horas);
        this.visitas.add(valor);

        if (this.visitas.size() >= 5) {
            this.plano = new PlanoFidelidade();
        }
    }

    public double totalPago() {
        double soma = 0.0;
        for (double v : this.visitas) {
            soma += v;
        }
        return soma;
    }
}
