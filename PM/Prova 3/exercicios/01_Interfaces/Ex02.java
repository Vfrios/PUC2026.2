package exercicios;

/*
 * ============================================================================
 * EXERCÍCIO 02 — Múltiplas Interfaces (Habilidades)
 * ============================================================================
 * Enunciado:
 * 1. Crie duas interfaces:
 *    - IDesligavel: métodos void ligar() e void desligar()
 *    - IRegulavel: método void regular(int nivel)
 * 2. Crie a classe Ventilador que implementa AMBAS as interfaces:
 *    - Atributos privados: ligado (boolean) e nivel (int, inicia em 0).
 *    - ligar() -> ligado = true
 *    - desligar() -> ligado = false; nivel = 0
 *    - regular(int nivel):
 *        * Se !ligado -> lance IllegalStateException("Ventilador desligado")
 *        * Se nivel < 1 || nivel > 3 -> lance IllegalArgumentException("Nivel deve ser entre 1 e 3")
 *        * Caso contrário -> atualize this.nivel = nivel
 * 3. No main de Ex02:
 *    - Instancie um Ventilador, ligue-o, regule para o nível 2 e imprima.
 * ============================================================================
 */

public class Ex02 {
    public static void main(String[] args) {
        Ventilador v = new Ventilador(true, 2);
        IO.println(v.ligar());
        IO.println(v.regular(2));
    }
}

public interface IDesligavel {
    public void ligar();

    public void desligar();

}

public interface IRegulavel {
    public void regular(int nivel);
}

public class Ventilador implements IDesligavel, IRegulavel{
    private boolean ligado;
    private int nivel = 0;

    Ventilador(boolean ligado, int nivel) {
        this.ligado = ligado;
        this.nivel = nivel;
    }
    public void ligar() {
        ligado = true;
    }

    public void desligar() {
        ligado = false;
        nivel = 0;
    }

    public void regular(int nivel) {
    }
    if(!ligado)throw new IllegalArgumentException("Nao esta ligado");
    if(nivel<1||nivel>3){
        throw new IllegalArgumentException("NIvel errado")
    }else this.nivel=nivel;
    
}

/*
 * ============================================================================
 * CORREÇÃO E OBSERVAÇÕES (Exercício 02)
 * ============================================================================
 * | Linha      | O que aconteceu                              | Como corrigir (Regra de Prova)                                     |
 * |------------|----------------------------------------------|--------------------------------------------------------------------|
 * | 26         | Passou (true, 2) no construtor e não imprimiu| Chame v.ligar(), v.regular(2) e imprima                            |
 * | 30, 37, 41 | Mais de um public no mesmo arquivo           | Em arquivo único, só Ex02 é public                                 |
 * | 58-63      | Fechou } do regular antes dos ifs            | Remova a } da linha 59 para os ifs ficarem dentro do método        |
 * | 60         | IllegalArgumentException para !ligado        | Estado inválido lança IllegalStateException                        |
 * | 62         | Faltou ; no throw                            | Adicione ; ao final da linha                                       |
 * | 49, 53, 58 | Sem @Override                                | Sempre use @Override ao implementar métodos de interface           |
 * ============================================================================
 * Nota estimada: 7,0 / 10
 */
