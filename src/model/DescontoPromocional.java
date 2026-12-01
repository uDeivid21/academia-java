package model;

public class DescontoPromocional implements PoliticaDesconto{
    private double valorFixoMaximo;

    public DescontoPromocional(double valorFixoMaximo) {
        this.valorFixoMaximo = valorFixoMaximo;
    }

    @Override
    public double calcularDesconto(double valorBase, double percentual) {
        if (valorBase <= 0 || percentual <= 0) {
            return 0;
        }
        double desconto = valorBase * (percentual / 100);
        return Math.min(desconto, valorFixoMaximo);
    }
}
