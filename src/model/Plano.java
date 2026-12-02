package model;

public abstract class Plano {
    private String codigo;
    private String nome;
    private double valorBase;
    private boolean ativo;

    public Plano(String codigo, String nome, double valorBase) {
        if (codigo == null || codigo.isBlank() || nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Código e nome do plano são obrigatórios!");
        }
        if (valorBase <= 0) {
            throw new IllegalArgumentException("Valor da base tem que maior que zero.");
        }
        this.codigo = codigo;
        this.nome = nome;
        this.valorBase = valorBase;
        this.ativo = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getValorBase() {
        return valorBase;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void desativar(boolean possuiMatriculaAtiva) {
        if (possuiMatriculaAtiva) {
            throw new IllegalStateException("Não é possível desativar o plano com matrícula ativa!");
        }
        this.ativo = false;
    }

    public abstract double calcularValorFinal();
}
