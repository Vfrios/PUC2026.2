package exercicios;

/*
 * ============================================================================
 * EXERCÍCIO 09 — Mudança de Estado por Interface (Mesmo Modelo do Ex08)
 * ============================================================================
 * Enunciado:
 * Uma plataforma de streaming cobra taxas diferentes conforme o plano do usuário.
 * 1. Crie a interface IPlano com o método:
 *    - double calcularTaxa(double valorAluguel);
 * 2. Crie duas classes que implementam IPlano:
 *    - PlanoBasico: cobra 20% de taxa (valorAluguel * 0.20).
 *    - PlanoPremium: cobra 0.0 (isento de taxa).
 * 3. Crie a classe Usuario:
 *    - Atributos privados: nome (String), plano (IPlano, inicia como new PlanoBasico()).
 *    - Construtor recebendo nome (valide nulo/vazio -> IllegalArgumentException).
 *    - Método void assinarPremium(): altera plano = new PlanoPremium().
 *    - Método double alugarFilme(double valor):
 *        * Se valor <= 0 -> IllegalArgumentException("Valor invalido")
 *        * Calcula taxa = plano.calcularTaxa(valor)
 *        * Retorna valor + taxa.
 * 4. No main de Ex09:
 *    - Crie um Usuario, imprima o valor de alugarFilme(20.0) no Plano Básico.
 *    - Chame assinarPremium() e imprima alugarFilme(20.0) no Plano Premium.
 * ============================================================================
 */

public class Ex09 {
    public static void main(String[] args) {
        Usuario u1 = new Usuario("Vitor");
        IO.println(u1.alugarFilme(20.0));
        u1.assinarPremium();
        IO.println(u1.alugarFilme(20.0));
    }
}


interface IPlano {
    double calcularTaxa(double valorAluguel);
}

class PlanoBasico implements IPlano{
    private final static  double TAXA = 0.20;
    @Override
    double calcularTaxa(double valorAluguel){
        return valorAluguel+(valorAluguel*TAXA);
    }
}

class PlanoPremium implements IPlano{
    private final static double TAXA =0.0;
    @Override 
    double calcularTaxa(double valorAluguel){
        return valorAluguel+(valorAluguel*TAXA);
    }
}


class Usuario {
    private String nome;
    private IPlano plano = new PlanoBasico; 

    public Usuario(String nome){
        if(nome==null||nome.isBlank())
            throw new IllegalArgumentException("Nome invalido");
        this.nome=nome;
    }

    public void assinarPremium(){
        plano = new PlanoPremium();
    }
    
    public double alugarFilme(double valor){
        if(valor<=0)throw new IllegalArgumentException("Valor invalido");
        double taxa = plano.calcularTaxa(valor);
        return valor+taxa;
    }
}
