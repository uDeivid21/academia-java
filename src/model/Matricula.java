package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Matricula {
    private String codigo;
    private Aluno aluno;
    private Plano plano;
    private StatusMatricula status;
    private double valorTotal;
    private final List<ItemCobranca> itens = new ArrayList<>();

    public Matricula(String codigo, Aluno aluno, Plano plano) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Codigo da matricula e obrigatorio.");
        }
        if (aluno == null || !aluno.isAtivo()) {
            throw new IllegalStateException("Matricula exige um aluno ativo.");
        }
        if (plano == null || !plano.isAtivo()) {
            throw new IllegalStateException("Matricula exige um plano ativo.");
        }
        this.codigo = codigo;
        this.aluno = aluno;
        this.plano = plano;
        this.status = StatusMatricula.ABERTA;
        this.itens.add(new ItemCobranca("Plano " + plano.getNome(), plano.calcularValorFinal()));
        recalcularTotal();
    }

    public String getCodigo() {
        return codigo;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Plano getPlano() {
        return plano;
    }

    public StatusMatricula getStatus() {
        return status;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public List<ItemCobranca> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public void adicionarItem(ItemCobranca item) {
        if (status == StatusMatricula.CANCELADA || status == StatusMatricula.CONCLUIDA) {
            throw new IllegalStateException("Nao e possivel adicionar itens em matricula encerrada ou cancelada.");
        }
        if (item == null) {
            throw new IllegalArgumentException("Item de cobranca invalido.");
        }
        itens.add(item);
        recalcularTotal();
    }

    public void aplicarPoliticaDesconto(PoliticaDesconto politica, double percentual) {
        if (status == StatusMatricula.CANCELADA || status == StatusMatricula.CONCLUIDA) {
            throw new IllegalStateException("Matricula cancelada ou concluida nao recebe desconto.");
        }
        if (politica != null) {
            double desconto = politica.calcularDesconto(plano.calcularValorFinal(), percentual);
            itens.removeIf(i -> i.getDescricao().startsWith("Desconto"));
            if (desconto > 0) {
                itens.add(new ItemCobranca("Desconto aplicado", -desconto));
            }
            recalcularTotal();
        }
    }

    public void confirmar() {
        if (status == StatusMatricula.CANCELADA) {
            throw new IllegalStateException("Matricula cancelada nao pode ser confirmada.");
        }
        this.status = StatusMatricula.CONFIRMADA;
    }

    public void cancelar() {
        if (status == StatusMatricula.CONCLUIDA) {
            throw new IllegalStateException("Matricula concluida nao pode ser cancelada.");
        }
        this.status = StatusMatricula.CANCELADA;
    }

    public void concluir() {
        if (status == StatusMatricula.CANCELADA) {
            throw new IllegalStateException("Matricula cancelada nao pode ser concluida.");
        }
        this.status = StatusMatricula.CONCLUIDA;
    }

    private void recalcularTotal() {
        double soma = 0.0;
        for (ItemCobranca item : itens) {
            soma += item.getValor();
        }
        this.valorTotal = Math.max(0.0, soma);
    }
}
