import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

public class Simulado3 {
    public static void main(String[] args) {
        // Área livre para testar suas classes e lambdas
    }
}

class Emprestimo {
    private LocalDateTime retirada;
    private LocalDateTime devolucao;

    public Emprestimo() {
        this.retirada = LocalDateTime.now();
    }

    public int registrarDevolucao() {
        if (this.devolucao != null) {
            throw new IllegalStateException("Empréstimo já devolvido.");
        }
        this.devolucao = LocalDateTime.now();
        return duracaoHoras();
    }

    public int duracaoHoras() {
        if (this.devolucao == null) return 0;
        return (int) Duration.between(this.retirada, this.devolucao).toHours();
    }

    public boolean ehNaData(LocalDate data) {
        return this.retirada.toLocalDate().equals(data);
    }
}

class Leitor {
    private String nome;
    private String matricula;
    private List<Emprestimo> emprestimos = new LinkedList<>();
    // TODO (Questão 2): adicionar atributo da interface de perfil e método mudarPerfil

    public Leitor(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    public int registrarRetirada() {
        // TODO (Questão 1): implementar validação de empréstimo em aberto e registro
        return 0;
    }

    public boolean retirouNoDia(LocalDate data) {
        return this.emprestimos.stream().anyMatch(e -> e.ehNaData(data));
    }

    public int quantEmprestimos() {
        return this.emprestimos.size();
    }

    @Override
    public String toString() {
        return nome + " (" + matricula + ")";
    }
}

// TODO (Questão 2 e 3a): Criar enum ETipoCupom, classe Cupom, interface IPerfilLeitor,
// classes Assinante e Visitante

class Biblioteca {
    private Map<Integer, Leitor> leitores = new HashMap<>();
    private List<Emprestimo> emprestimos = new LinkedList<>();

    public String relatorioLeitores(Predicate<Leitor> cond) {
        // TODO (Questão 3b): implementar com leitores.values().stream()
        return "";
    }

    public double mediaDuracaoEmprestimos() {
        // TODO (Questão 3c): implementar com emprestimos.stream()
        return 0.0;
    }
}
