package exercicios;

import java.util.ArrayList;
import java.util.List;

/*
 * ============================================================================
 * EXERCÍCIO 05 — Interfaces, Habilidades e UML (Nível Difícil)
 * ============================================================================
 * Leia o diagrama UML abaixo e implemente exatamente o que ele pede:
 *
 *  «interface» IRecarregavel          «interface» IVoador
 *  + recarregar(int carga): void      + decolar(): void
 *  + nivelBateria(): int              + pousar(): void
 *          ^                                  ^
 *          : (implements)                     : (implements)
 *          +----------------+-----------------+
 *                           |
 *                        Drone
 *  - bateria: int (inicia em 50)
 *  - voando: boolean (inicia em false)
 *  + Drone()
 *  + recarregar(int carga): void
 *  + nivelBateria(): int
 *  + decolar(): void
 *  + pousar(): void
 *
 * Regras de negócio e robustez:
 * 1. recarregar(int carga):
 *    - Se carga <= 0 -> lance IllegalArgumentException("Carga invalida")
 *    - Se bateria + carga > 100 -> bateria = 100; senão bateria += carga.
 * 2. decolar():
 *    - Se voando -> lance IllegalStateException("Ja esta voando")
 *    - Se bateria < 20 -> lance IllegalStateException("Bateria insuficiente")
 *    - Caso contrário -> voando = true; bateria -= 20;
 * 3. pousar():
 *    - Se !voando -> lance IllegalStateException("Nao esta voando")
 *    - Caso contrário -> voando = false;
 * 4. No main de Ex05:
 *    - Crie um Drone, tente decolar, pouse, recarregue 30 e imprima o nivelBateria().
 *    - Crie uma List<IRecarregavel>, adicione o drone e recarregue todos com 10.
 * ============================================================================
 */

public class Ex05 {
    public static void main(String[] args) {
        Drone d1 = new Drone();
        d1.decolar();
        d1.pousar();
        d1.recarregar(30);
        IO.println(d1.nivelBateria());

        List<IRecarregavel> recargas = new ArrayList<>();
        recargas.add(d1);
        for (IRecarregavel r : recargas) {
            r.recarregar(10);
        }
        
    }
}


interface IRecarregavel{
    void recarregar(int carga);

    int nivelBateria();

}

interface IVoador{
    void decolar();

    void pousar();
}


class Drone implements IRecarregavel, IVoador {
    private int bateria;
    private boolean voando;

    public Drone() {
        this.bateria = 50;
        this.voando = false;
    }

    @Override
    public void recarregar(int carga) {
        if (carga <= 0) {
            throw new IllegalArgumentException("Carga invalida");
        }
        if (this.bateria + carga > 100) {
            this.bateria = 100;
        } else {
            this.bateria += carga;
        }
    }

    @Override
    public int nivelBateria(){
        return bateria;
    }

    @Override
    public void decolar(){
     
        if(voando)throw new IllegalStateException("Ja esta voando");
        if(bateria<20){
            throw new IllegalStateException("Bateria insuficiente");
        }else {
            voando=true;
            bateria-=20;
        }
    }

    @Override
    public void pousar(){
        if (!voando)
            throw new IllegalStateException("Nao esta voando");
        else voando=false;
    }
}
