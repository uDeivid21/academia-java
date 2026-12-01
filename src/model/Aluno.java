package model;

public class Aluno {
    private String id;
    private String nome;
    private String cpf;
    private boolean ativo;

    public Aluno(String id, String nome, String cpf) {
        if (id == null || id.isBlank() || nome == null || nome.isBlank() || cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("ID, nome e CPF sao obrigatorios.");
        }
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.ativo = true;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void atualizarNome(String novoNome){
        if (novoNome == null || novoNome.isBlank()){
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        this.nome = novoNome;
    }

    public void inativar(boolean possuiMatriculaAtiva){
        this.ativo = false;
    }

}
