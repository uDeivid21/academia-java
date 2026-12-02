package service;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class AcademiaService {
    private final List<Aluno> alunos = new ArrayList<>();
    private final List<Plano> planos = new ArrayList<>();
    private final List<Matricula> matriculas = new ArrayList<>();

    public void cadastrarAluno(Aluno aluno) {
        if (buscarAlunoPorId(aluno.getId()) != null) {
            throw new IllegalArgumentException("Já existe aluno com este ID!");
        }
        alunos.add(aluno);
    }

    public Aluno buscarAlunoPorId(String id) {
        for (Aluno a : alunos) {
            if (a.getId().equalsIgnoreCase(id)) return a;
        }
        return null;
    }

    public List<Aluno> listarAlunos() {
        return new ArrayList<>(alunos);
    }

    public void inativarAluno(String id) {
        Aluno aluno = buscarAlunoPorId(id);
        if (aluno == null) throw new IllegalArgumentException("Aluno não encontrado.");
        boolean possuiAtiva = false;
        for (Matricula m : matriculas) {
            if (m.getAluno().getId().equalsIgnoreCase(id)
                    && (m.getStatus() == StatusMatricula.ABERTA
                    || m.getStatus() == StatusMatricula.CONFIRMADA)) {
                possuiAtiva = true;
                break;
            }
        }
        aluno.inativar(possuiAtiva);
    }

    public void cadastrarPlano(Plano plano) {
        if (buscarPlanoPorCodigo(plano.getCodigo()) != null) {
            throw new IllegalArgumentException("Já existe plano com este código!");
        }
        planos.add(plano);
    }

    public Plano buscarPlanoPorCodigo(String codigo) {
        for (Plano p : planos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) return p;
        }
        return null;
    }

    public List<Plano> listarPlanos() {
        return new ArrayList<>(planos);
    }

    public void desativarPlano(String codigo) {
        Plano plano = buscarPlanoPorCodigo(codigo);
        if (plano == null) throw new IllegalArgumentException("Plano não encontrado.");
        boolean possuiAtiva = false;
        for (Matricula m : matriculas) {
            if (m.getPlano().getCodigo().equalsIgnoreCase(codigo)
                    && (m.getStatus() == StatusMatricula.ABERTA || m.getStatus() == StatusMatricula.CONFIRMADA)) {
                possuiAtiva = true;
                break;
            }
        }
        plano.desativar(possuiAtiva);
    }

    public Matricula abrirMatricula(String codigo, String idAluno, String codPlano) {
        Aluno aluno = buscarAlunoPorId(idAluno);
        if (aluno == null) throw new IllegalArgumentException("Aluno não encontrado.");
        Plano plano = buscarPlanoPorCodigo(codPlano);
        if (plano == null) throw new IllegalArgumentException("Plano não encontrado.");
        Matricula matricula = new Matricula(codigo, aluno, plano);
        matriculas.add(matricula);
        return matricula;
    }

    public Matricula buscarMatriculaPorCodigo(String codigo) {
        for (Matricula m : matriculas) {
            if (m.getCodigo().equalsIgnoreCase(codigo)) return m;
        }
        return null;
    }

    public List<Matricula> listarMatriculas() {
        return new ArrayList<>(matriculas);
    }

    public String gerarRelatorioPorSituacao() {
        StringBuilder sb = new StringBuilder("=== RELATÓRIO DE MATRÍCULAS POR SITUACÃO ===\n");
        for (StatusMatricula status : StatusMatricula.values()) {
            int qtd = 0;
            double total = 0.0;
            for (Matricula m : matriculas) {
                if (m.getStatus() == status) {
                    qtd++;
                    total += m.getValorTotal();
                }
            }
            sb.append(String.format("%-12s | Qtd: %d | Total: R$ %.2f\n", status, qtd, total));
        }
        return sb.toString();
    }

    public String gerarRelatorioGeral() {
        long alunosAtivos = alunos.stream().filter(Aluno::isAtivo).count();
        long planosAtivos = planos.stream().filter(Plano::isAtivo).count();
        double receitaValida = 0.0;
        for (Matricula m : matriculas) {
            if (m.getStatus() == StatusMatricula.CONFIRMADA || m.getStatus() == StatusMatricula.CONCLUIDA) {
                receitaValida += m.getValorTotal();
            }
        }
        return String.format(
                "=== RESUMO GERAL DA ACADEMIA ===\nAlunos ativos: %d/%d | Planos ativos: %d/%d " +
                        "| Receita confirmada/concluída: R$ %.2f\n",
                alunosAtivos, alunos.size(), planosAtivos, planos.size(), receitaValida
        );
    }
}
