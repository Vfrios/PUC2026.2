package exercicios;

/*
 * ============================================================================
 * QUESTÃO ESTILO PROVA 01 — Nível Fácil/Médio (Sem passo a passo)
 * ============================================================================
 * Enunciado (texto corrido, como na prova):
 *
 * "Uma academia precisa calcular o valor da mensalidade de seus alunos.
 * Todo aluno tem um nome e um plano de treino. No plano BÁSICO, a mensalidade
 * é fixa em R$ 100,00. No plano COMPLETO, o aluno paga R$ 150,00, mas tem
 * direito a aulas extras: cada aula extra custa R$ 20,00.
 *
 * O sistema deve permitir que um aluno mude de plano a qualquer momento sem
 * perder seu cadastro. Além disso, alunos com nomes nulos ou vazios e
 * quantidades negativas de aulas extras devem ser rejeitados.
 *
 * Tarefa:
 * 1. Complete o UML base abaixo para atender aos novos requisitos:
 *
 *    +-------------------------------+
 *    | Aluno                         |
 *    +-------------------------------+
 *    | - nome: String                |
 *    +-------------------------------+
 *    | + Aluno(nome: String)         |
 *    | + calcularMensalidade(): double|
 *    +-------------------------------+
 *
 * 2. Modele e implemente as interfaces e classes necessárias respeitando OO e SOLID.
 * 3. No main, crie um aluno no plano Básico, imprima sua mensalidade, mude-o
 *    para o plano Completo com 2 aulas extras e imprima a nova mensalidade."
 * ============================================================================
 */

public class QuestaoEstiloProva01 {
    public static void main(String[] args) {
        Aluno a1 = new Aluno("V");
        IO.println(a1.calcularMensalidade());
        a1.mudarPlano(new PlanoCompleto(2));
        IO.println(a1.calcularMensalidade());
    }
}


interface IPlanoTreino {
    double calcularMensalidade();
}

class PlanoBaseico implements IPlanoTreino {
    private final static double VALOR = 100.0;
    @Override
    public double calcularMensalidade() {
        return VALOR;
    }
}

class PlanoCompleto implements IPlanoTreino {
    private final static double VALOR = 150.0;
    private final static double VALOR_AULAS = 20.0;
    private int aulasExtras;

    public PlanoCompleto(int aulasExtras) {
        if(aulasExtras<0)
            throw new IllegalArgumentException("Aulas manor que 0");
        this.aulasExtras = aulasExtras;
    }

    @Override 
    public double calcularMensalidade() {
        return VALOR + (aulasExtras * VALOR_AULAS);
    }
}


class Aluno {
    private IPlanoTreino plano = new PlanoBaseico();
    private String nome;

    public Aluno(String nome) {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("Nome invalifo");
        this.nome = nome;
    }
    
    public void mudarPlano(IPlanoTreino novo) {
        if (novo == null) {
            this.plano = novo;
        }
    }
    
    public double calcularMensalidade() {
        return this.plano.calcularMensalidade();
    }

}
