package exercicios;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * ============================================================================
 * SIMULADO 03 (EXTREMO) — 1h30 | 25 pontos | Formato Real de Prova
 * ============================================================================
 * CONTEXTO:
 * "Um hospital gerencia internações de pacientes em diferentes alas. Toda ala
 * possui código (positivo) e diária base (positiva), podendo ser AlaComum
 * (sem acréscimo) ou AlaUTI (acrescenta R$ 350,00 por dia se possuir
 * monitoramento contínuo). Além disso, cada leito possui um tipo: ENFERMARIA
 * (sem taxa), APARTAMENTO (+30% na diária) ou SUITE (+60% na diária).
 *
 * Cada internação possui número (positivo), paciente (nome não vazio), ala,
 * tipo de leito, quantidade de dias, um indicador se já teve alta (boolean),
 * e um convênio médico que define o desconto sobre o valor total: Particular
 * (0%), Empresarial (25%) ou Idoso (40%, mas se passar de 10 dias o desconto
 * sobe para 50%). O paciente pode alterar seu convênio durante a internação,
 * antes da alta. As internações são ordenáveis naturalmente pelo número.
 * O hospital mantém todas as internações para emitir relatórios ordenados
 * e calcular o faturamento total."
 *
 * ----------------------------------------------------------------------------
 * QUESTÃO 1 (8 pts) — UML Completa (no papel ou em comentário):
 * Complete o UML base:
 *   Hospital (- nome, - internacoes: List<Internacao>, + faturamentoTotal(): double)
 *   Internacao (- numero: int, - dias: int, + valorTotal(): double)
 *
 * QUESTÃO 2 (4 pts) — Apenas 1 método com robustez (em Internacao):
 * Escreva APENAS o método `public void registrarAlta(int dias)`:
 * - Se já teve alta -> IllegalStateException("Paciente ja teve alta")
 * - Se dias <= 0 -> IllegalArgumentException("Dias invalidos")
 * - Caso contrário -> atualiza dias e marca alta = true.
 *
 * QUESTÃO 3 (5 pts) — Enum + Método de Classe Concreta:
 * Escreva APENAS o `enum ETipoLeito` (com atributo e getter) e o método
 * `diariaFinal()` da classe `AlaUTI` (supondo que `Ala` tem `getDiariaBase()`).
 *
 * QUESTÃO 4 (5 pts) — Relatório em Hospital:
 * Escreva APENAS o método `public List<Internacao> internacoesOrdenadas()`
 * na classe `Hospital` (devolve uma cópia ordenada da lista, sem alterar a original).
 *
 * QUESTÃO 5 (3 pts) — main com try/catch:
 * No main abaixo, simule a leitura de número e dias com IO.readln, trate
 * NumberFormatException, IllegalArgumentException e IllegalStateException.
 * ============================================================================
 */

public class Simulado03_Extremo {
    public static void main(String[] args) {
        
    }
}
