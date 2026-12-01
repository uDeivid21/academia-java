package model;

public class ItemCobranca {
    private String descricao;
    private double valor;

    public ItemCobranca(String descricao, double valor) {
        if (descricao == null || descricao.isBlank()){
            throw new IllegalArgumentException("Descrição do item é obrigatório!");
        }
        if (valor < 0) {
            throw new IllegalArgumentException("Valor negativo do item não existe.");
        }
        this.descricao = descricao;
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }
}
