package model;

public class DescontoEstudante implements PoliticaDesconto{
    private double percentualMaximo;

    public DescontoEstudante(double percentualMaximo) {
        this.percentualMaximo = percentualMaximo;
    }

    @Override
    public double calcularDesconto(double valorBase, double percentual) {
        return valorBase * (percentual / 100.0);
    }
}
