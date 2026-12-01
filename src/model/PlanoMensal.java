package model;

public class PlanoMensal extends Plano{
    private double taxaMatricula;

    public PlanoMensal(String codigo, String nome, double valorBase, double taxaMatricula) {
        super(codigo, nome, valorBase);
        if (taxaMatricula < 0){
            throw new IllegalArgumentException("Taxa de Matrícula negativa não existe.");
        }
        this.taxaMatricula = taxaMatricula;
    }

    @Override
    public double calcularValorFinal() {
        return getValorBase() + taxaMatricula;
    }
}
