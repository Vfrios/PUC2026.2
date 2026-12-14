package exercicios;

import java.util.ArrayList;
import java.util.List;

/*
 * ============================================================================
 * EXERCÍCIO 04 — Interfaces e Habilidades (Nível Difícil / Estilo Prova)
 * ============================================================================
 * Enunciado:
 * Uma empresa de automação residencial controla diferentes dispositivos.
 * 1. Crie a interface IDesligavel com os métodos:
 *    - void ligar()
 *    - void desligar()
 *    - boolean estaLigado()
 * 2. Crie a interface IRegulavel com o método:
 *    - void regular(int nivel)
 * 3. Crie a classe ArCondicionado que implementa IDesligavel e IRegulavel:
 *    - Atributos privados: ligado (boolean), temperatura (int).
 *    - Construtor SEM parâmetros: inicia ligado = false e temperatura = 22.
 *    - ligar(): altera ligado para true.
 *    - desligar(): altera ligado para false.
 *    - estaLigado(): retorna ligado.
 *    - regular(int nivel):
 *        * Se !ligado -> lance IllegalStateException("Ar desligado")
 *        * Se nivel < 16 || nivel > 30 -> lance IllegalArgumentException("Temperatura invalida")
 *        * Caso contrário -> atualize temperatura = nivel.
 * 4. Crie a classe ControleCentral:
 *    - Atributo privado: List<IDesligavel> dispositivos = new ArrayList<>();
 *    - Método void adicionar(IDesligavel d):
 *        * Se d == null -> lance IllegalArgumentException("Dispositivo nulo")
 *        * Adicione d na lista.
 *    - Método int desligarTodos():
 *        * Percorra a lista, desligue apenas os que estiverem ligados (estaLigado())
 *          e retorne a quantidade de dispositivos que foram desligados.
 * 5. No main de Ex04:
 *    - Crie um ControleCentral, um ArCondicionado, ligue o ar, regule para 20,
 *      adicione no controle, chame desligarTodos() e imprima quantos foram desligados.
 * ============================================================================
 */

public class Ex04 {
    public static void main(String[] args) {
        ArCondicionado arc = new ArCondicionado();
        ControleCentral cc = new ControleCentral();
        arc.ligar();
        arc.regular(20);
        cc.adicionar(arc);
        IO.println(cc.desligarTodos());
    }
}


interface IDesligavel {
    void ligar();

    void desligar();

    boolean estaLigado();
}

interface IRegulavel {
    void regular(int nivel);
}


class ArCondicionado implements IDesligavel, IRegulavel {
    private boolean ligado;
    private int temperatura;

    ArCondicionado() {
        this.ligado = false;
        this.temperatura = 22;
    }

    @Override 
    public void ligar() {
        ligado = true;
    }
    
    @Override 
    public void desligar() {
        ligado = false;
    }
    
    @Override 
    public boolean estaLigado() {
        return true;
    }

    @Override
    public void regular(int nivel) {
        if (!ligado)
            throw new IllegalStateException("DESLIGADO");
        if (nivel < 16 || nivel > 30) {
            throw new IllegalArgumentException("PRECISA ESTAR ENTRE O INTERVALO");
        } else
            temperatura = nivel;
    }
}
/* 4. Crie a classe ControleCentral:
 *    - Atributo privado: List<IDesligavel> dispositivos = new ArrayList<>();
 *    - Método void adicionar(IDesligavel d):
 *        * Se d == null -> lance IllegalArgumentException("Dispositivo nulo")
 *        * Adicione d na lista.
 *    - Método int desligarTodos():
 *        * Percorra a lista, desligue apenas os que estiverem ligados (estaLigado())
 *          e retorne a quantidade de dispositivos que foram desligados.
 */

class ControleCentral {
    private List<IDesligavel> dispositivos = new ArrayList<>();

    public void adicionar(IDesligavel d) {
        if (d == null)
            throw new IllegalArgumentException("DISPOSITIVO NULO");
        dispositivos.add(d);
    }

    public int desligarTodos() {
        int qnt = 0;
        for (IDesligavel d : dispositivos) {
            if (d.estaLigado() == true)
                d.desligar();
            qnt++;
        }
        return qnt;
    }
}


/*
 * ============================================================================
 * CORREÇÃO E OBSERVAÇÕES (Exercício 04)
 * ============================================================================
 * | Linha   | O que aconteceu                        | Como corrigir (Regra de Prova)                                  |
 * |---------|----------------------------------------|-----------------------------------------------------------------|
 * | 88      | return true; em estaLigado()           | Retorne o atributo: return this.ligado;                         |
 * | 121     | private int count = 0; no método       | Variável local não tem private: use apenas int count = 0;       |
 * | 123-125 | if sem chaves { }                      | Coloque { d.desligar(); count++; } para só contar se desligar   |
 * ============================================================================
 * Nota estimada: 8,5 / 10
 */