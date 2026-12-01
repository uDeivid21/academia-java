package model;

public class PlanoAnual extends Plano {
    private double descontoFidelidade;
    private int mesesFidelidade;

    public PlanoAnual(String codigo, String nome, double valorBase, double descontoFidelidade, int mesesFidelidade) {
        super(codigo, nome, valorBase);
        this.descontoFidelidade = descontoFidelidade;
        this.mesesFidelidade = mesesFidelidade;
    }

    public int getMesesFidelidade(){
        return mesesFidelidade;
    }

    @Override
    public double calcularValorFinal() {
        return getValorBase() - descontoFidelidade; // Calcula valor do plano anual descontado
    }
}
