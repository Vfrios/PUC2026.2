package exercicios;

import java.util.ArrayList;
import java.util.List;

/*
 * ============================================================================
 * EXERCÍCIO 03 — Múltiplas Interfaces e Polimorfismo (Nível Médio)
 * ============================================================================
 * Enunciado:
 * 1. Crie duas interfaces:
 *    - IConectavel: void conectar(); void desconectar(); boolean estaConectado();
 *    - IAtualizavel: void atualizarFirmware(String versao);
 * 2. Crie a classe SmartTV que implementa IConectavel e IAtualizavel:
 *    - Atributos privados: conectado (boolean), versaoFirmware (String, inicia em "1.0").
 *    - conectar() -> conectado = true
 *    - desconectar() -> conectado = false
 *    - estaConectado() -> retorna conectado
 *    - atualizarFirmware(String versao):
 *        * Se !conectado -> lance IllegalStateException("TV desconectada")
 *        * Se versao == null || versao.isBlank() -> lance IllegalArgumentException("Versao invalida")
 *        * Caso contrário -> atualize this.versaoFirmware = versao
 * 3. No main de Ex03:
 *    - Crie uma List<IConectavel> dispositivos = new ArrayList<>();
 *    - Adicione uma SmartTV na lista, conecte-a, e se ela for IAtualizavel (use instanceof),
 *      atualize o firmware para "2.0".
 * ============================================================================
 */

public class Ex03 {
    public static void main(String[] args) {
        List<IConectavel> dispositivos = new ArrayList<>();
        dispositivos = new SmartTV(true, "2.0");
        
    }
}

interface IConectavel {
    void conectar();

    void desconectar();

    void estaConectado();
}

interface IAtualizavel {
    void atualizarFirmware(String versao);
}

class SmartTV implements IConectavel, IAtualizavel {
    private bollean conectado;
    private String versaoFirmware = "1.0";

    SmartTV(boolean conectado, String versao) {
        if(!conectado) throw new IllegalArgumentException("NAO conectado");
        if (versao == null || versao.isBlank()) {
            throw new IllegalArgumentException("Vesao esta vazio");
        }
        this.conectado = conectado;
        this.versaoFirmware = versao;
    }
    @Override 
    public atualizarFirmware(String versao);
}

/*
 * ============================================================================
 * CORREÇÃO E OBSERVAÇÕES (Exercício 03)
 * ============================================================================
 * | Linha | O que aconteceu                              | Como corrigir (Regra de Prova)                                     |
 * |-------|----------------------------------------------|--------------------------------------------------------------------|
 * | 33    | dispositivos = new SmartTV(...)              | List usa .add(new SmartTV()) e percorre com for                    |
 * | 43    | void estaConectado();                        | O retorno pedido é boolean estaConectado();                        |
 * | 51    | private bollean conectado;                   | Erro de digitação: boolean                                         |
 * | 54-61 | Construtor com parâmetros                    | Construtor sem parâmetros iniciando conectado=false, versao="1.0"  |
 * | 62-63 | Método sem void, sem corpo e faltaram 3      | Implementar todos os métodos da interface com @Override e { ... }  |
 * ============================================================================
 * Nota estimada: 4,0 / 10
 */
